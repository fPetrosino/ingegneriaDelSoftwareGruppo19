package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.ConflittoPrenotazioneException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @brief Contiene la logica delle prenotazioni: creazione (singola o ricorrente), modifica,
 *        cancellazione e ricerca delle aule disponibili.
 *
 * Per i controlli sulle sovrapposizioni si appoggia a GestoreConflitti.
 */
public class GestorePrenotazioni {
    private final Archivio archivio;
    private final ArchivioRepository repository;
    private final GestoreConflitti gestoreConflitti;

    /**
     * @brief Crea il gestore delle prenotazioni.
     * @param archivio archivio in memoria su cui lavorare
     * @param repository repository usato per salvare le modifiche
     * @param gestoreConflitti oggetto che controlla le sovrapposizioni
     */
    public GestorePrenotazioni(Archivio archivio, ArchivioRepository repository, GestoreConflitti gestoreConflitti) {
        this.archivio = archivio;
        this.repository = repository;
        this.gestoreConflitti = gestoreConflitti;
    }

    /**
     * @brief Restituisce le aule libere in un giorno e in una fascia oraria.
     * @param data giorno da controllare
     * @param inizio ora di inizio
     * @param fine ora di fine
     * @return aule libere, ordinate per codice
     * @throws ValidazioneException se manca qualche dato o se l'ora di fine non è dopo l'ora di inizio
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, LocalTime inizio, LocalTime fine)
            throws ValidazioneException {
        validaDataEOrario(data, inizio, fine);
        return archivio.getAule().values().stream()
                .filter(a -> gestoreConflitti.isAulaLibera(archivio.getPrenotazioni(), a, data, inizio, fine))
                .sorted(Comparator.comparing(Aula::getCodice, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    /**
     * @brief Crea una prenotazione non ricorrente e salva.
     * @param aula aula da prenotare
     * @param docente docente responsabile
     * @param tipo tipo di attività
     * @param denominazione nome del corso o titolo dell'attività
     * @param data giorno della prenotazione
     * @param oraInizio ora di inizio
     * @param oraFine ora di fine
     * @throws ValidazioneException se mancano dati, se gli orari non sono validi
     *         o se aula o docente non sono presenti in archivio
     * @throws ConflittoPrenotazioneException se l'aula o il docente sono già occupati in quella fascia
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void creaPrenotazioneSingola(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
                                        LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException {
        validaParametriBase(aula, docente, tipo, denominazione);
        validaDataEOrario(data, oraInizio, oraFine);
        verificaEsistenzaInArchivio(aula, docente);

        gestoreConflitti.verificaDisponibilita(archivio.getPrenotazioni(), aula, docente, data, oraInizio, oraFine);

        Prenotazione p = new Prenotazione(aula, docente, tipo, denominazione.trim(),
                data, oraInizio, oraFine, null);
        archivio.getPrenotazioni().add(p);
        Collections.sort(archivio.getPrenotazioni());
        repository.salva(archivio);
    }

    /**
     * @brief Crea una prenotazione che si ripete ogni settimana fino alla data di fine e salva.
     *
     * Prima controlla che nessuna delle occorrenze abbia conflitti: se anche una sola
     * si sovrappone, non viene creata nessuna prenotazione.
     * @param aula aula da prenotare
     * @param docente docente responsabile
     * @param tipo tipo di attività
     * @param denominazione nome del corso o titolo dell'attività
     * @param dataInizio giorno della prima occorrenza
     * @param oraInizio ora di inizio
     * @param oraFine ora di fine
     * @param dataFineRicorrenza ultimo giorno della ricorrenza
     * @throws ValidazioneException se mancano dati, se gli orari non sono validi,
     *         se la data di fine manca o è prima della data di inizio,
     *         o se aula o docente non sono presenti in archivio
     * @throws ConflittoPrenotazioneException se almeno una occorrenza si sovrappone a un'altra prenotazione
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void creaPrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
                                          LocalDate dataInizio, LocalTime oraInizio, LocalTime oraFine,
                                          LocalDate dataFineRicorrenza)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException {
        validaParametriBase(aula, docente, tipo, denominazione);
        validaDataEOrario(dataInizio, oraInizio, oraFine);
        verificaEsistenzaInArchivio(aula, docente);

        if (dataFineRicorrenza == null) {
            throw new ValidazioneException("La data di fine ricorrenza e obbligatoria");
        }
        if (dataFineRicorrenza.isBefore(dataInizio)) {
            throw new ValidazioneException("La data di fine ricorrenza non puo precedere la data di inizio");
        }

        SerieRicorrente serie = new SerieRicorrente(dataInizio, dataFineRicorrenza);
        List<LocalDate> dateOccorrenze = serie.generaDateOccorrenze();

        for (LocalDate d : dateOccorrenze) {
            gestoreConflitti.verificaDisponibilita(archivio.getPrenotazioni(), aula, docente, d, oraInizio, oraFine);
        }

        for (LocalDate d : dateOccorrenze) {
            Prenotazione p = new Prenotazione(aula, docente, tipo, denominazione.trim(),
                    d, oraInizio, oraFine, serie);
            archivio.getPrenotazioni().add(p);
        }
        Collections.sort(archivio.getPrenotazioni());
        repository.salva(archivio);
    }

    /**
     * @brief Sostituisce una prenotazione con i nuovi dati, mantenendo lo stesso id e la stessa serie.
     *
     * La prenotazione originale viene tolta prima del controllo dei conflitti, così non va in conflitto
     * con se stessa. Se c'è un errore, viene rimessa com'era.
     * @param originale prenotazione da modificare
     * @param aula nuova aula
     * @param docente nuovo docente
     * @param tipo nuovo tipo di attività
     * @param denominazione nuova denominazione
     * @param data nuova data
     * @param oraInizio nuova ora di inizio
     * @param oraFine nuova ora di fine
     * @throws ValidazioneException se originale è null o se i nuovi dati non sono validi
     * @throws ConflittoPrenotazioneException se i nuovi dati si sovrappongono a un'altra prenotazione
     * @throws PersistenzaException se il salvataggio su file fallisce
     * @throws EntitaNonTrovataException se la prenotazione originale non è più presente in archivio
     */
    public void modificaPrenotazione(Prenotazione originale, Aula aula, Docente docente, TipoAttivita tipo,
                                     String denominazione, LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException, EntitaNonTrovataException {
        if (originale == null) throw new ValidazioneException("Selezionare una prenotazione da modificare");
        validaParametriBase(aula, docente, tipo, denominazione);
        validaDataEOrario(data, oraInizio, oraFine);
        verificaEsistenzaInArchivio(aula, docente);

        Prenotazione presente = null;
        for (Prenotazione p : archivio.getPrenotazioni()) {
            if (p.getId() == originale.getId()) { presente = p; break; }
        }
        if (presente == null) throw new EntitaNonTrovataException("Prenotazione non trovata");

        archivio.getPrenotazioni().remove(presente);
        try {
            gestoreConflitti.verificaDisponibilita(archivio.getPrenotazioni(), aula, docente, data, oraInizio, oraFine);
            Prenotazione modificata = new Prenotazione(presente.getId(), aula, docente, tipo,
                    denominazione.trim(), data, oraInizio, oraFine, presente.getSerieRicorrente());
            archivio.getPrenotazioni().add(modificata);
            Collections.sort(archivio.getPrenotazioni());
            repository.salva(archivio);
        } catch (ConflittoPrenotazioneException | PersistenzaException ex) {
            archivio.getPrenotazioni().add(presente);
            Collections.sort(archivio.getPrenotazioni());
            throw ex;
        }
    }

    /**
     * @brief Cancella una sola prenotazione e salva.
     * @param idPrenotazione id della prenotazione da cancellare
     * @throws EntitaNonTrovataException se non esiste una prenotazione con quell'id
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void cancellaPrenotazioneSingola(int idPrenotazione)
            throws EntitaNonTrovataException, PersistenzaException {
        boolean rimossa = archivio.getPrenotazioni().removeIf(p -> p.getId() == idPrenotazione);
        if (!rimossa) {
            throw new EntitaNonTrovataException("Prenotazione non trovata con id: " + idPrenotazione);
        }
        repository.salva(archivio);
    }

    /**
     * @brief Cancella tutte le occorrenze di una serie ricorrente.
     * @param idSerie id della serie
     * @return numero di prenotazioni cancellate (il salvataggio avviene solo se è maggiore di zero)
     * @throws ValidazioneException se l'id della serie non è valido (minore o uguale a zero)
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public int cancellaInteraSerie(int idSerie)
            throws ValidazioneException, PersistenzaException {
        if (idSerie <= 0) {
            throw new ValidazioneException("La prenotazione selezionata non appartiene a una serie ricorrente");
        }
        int prima = archivio.getPrenotazioni().size();
        archivio.getPrenotazioni().removeIf(p ->
                p.getSerieRicorrente() != null
                        && idSerie == p.getSerieRicorrente().getIdSerie());
        int rimosse = prima - archivio.getPrenotazioni().size();
        if (rimosse > 0) {
            repository.salva(archivio);
        }
        return rimosse;
    }

    /**
     * @brief Cancella le occorrenze di una serie a partire da una certa data (inclusa).
     *
     * Le occorrenze precedenti restano in archivio.
     * @param idSerie id della serie
     * @param daData prima data da cancellare
     * @return numero di prenotazioni cancellate (il salvataggio avviene solo se è maggiore di zero)
     * @throws ValidazioneException se l'id della serie non è valido o se la data è null
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public int cancellaSerieFutura(int idSerie, LocalDate daData)
            throws ValidazioneException, PersistenzaException {
        if (idSerie <= 0) {
            throw new ValidazioneException("La prenotazione selezionata non appartiene a una serie ricorrente");
        }
        if (daData == null) {
            throw new ValidazioneException("La data di riferimento e obbligatoria");
        }
        int prima = archivio.getPrenotazioni().size();
        archivio.getPrenotazioni().removeIf(p ->
                p.getSerieRicorrente() != null
                        && idSerie == p.getSerieRicorrente().getIdSerie()
                        && !p.getData().isBefore(daData));
        int rimosse = prima - archivio.getPrenotazioni().size();
        if (rimosse > 0) {
            repository.salva(archivio);
        }
        return rimosse;
    }

    /**
     * @brief Restituisce le prenotazioni filtrate per aula, docente e data (RF-15).
     *
     * I filtri si possono combinare: un filtro null non viene applicato.
     * @param filtroAula aula da usare come filtro, oppure null per tutte le aule
     * @param filtroDocente docente da usare come filtro, oppure null per tutti i docenti
     * @param filtroData giorno da usare come filtro, oppure null per tutte le date
     * @return prenotazioni filtrate, ordinate per data e ora
     */
    public List<Prenotazione> getPrenotazioniFiltrate(Aula filtroAula, Docente filtroDocente, LocalDate filtroData) {
        return archivio.getPrenotazioni().stream()
                .filter(p -> filtroAula == null || p.getAula().equals(filtroAula))
                .filter(p -> filtroDocente == null || p.getDocente().equals(filtroDocente))
                .filter(p -> filtroData == null || filtroData.equals(p.getData()))
                .sorted()
                .collect(Collectors.toList());
    }

    private void validaParametriBase(Aula aula, Docente docente, TipoAttivita tipo, String denominazione)
            throws ValidazioneException {
        if (aula == null) throw new ValidazioneException("Selezionare un'aula");
        if (docente == null) throw new ValidazioneException("Selezionare un docente");
        if (tipo == null) throw new ValidazioneException("Selezionare un tipo di attivita");
        if (denominazione == null || denominazione.trim().isEmpty()) {
            throw new ValidazioneException("La denominazione dell'attivita e obbligatoria");
        }
    }

    private void validaDataEOrario(LocalDate data, LocalTime inizio, LocalTime fine) throws ValidazioneException {
        if (data == null) throw new ValidazioneException("La data e obbligatoria");
        if (inizio == null || fine == null) throw new ValidazioneException("Gli orari di inizio e fine sono obbligatori");
        if (!fine.isAfter(inizio)) {
            throw new ValidazioneException("L'ora di fine deve essere successiva all'ora di inizio");
        }
    }

    private void verificaEsistenzaInArchivio(Aula aula, Docente docente) throws ValidazioneException {
        if (!archivio.getAule().containsValue(aula)) {
            throw new ValidazioneException("L'aula selezionata non esiste nell'archivio");
        }
        if (!archivio.getDocenti().containsValue(docente)) {
            throw new ValidazioneException("Il docente selezionato non esiste nell'archivio");
        }
    }
}
