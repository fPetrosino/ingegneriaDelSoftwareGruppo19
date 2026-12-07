package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.ConflittoPrenotazioneException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
- @brief Contiene la logica delle prenotazioni: creazione (singola o ricorrente), modifica,
-        cancellazione e ricerca delle aule disponibili.
 *
- Per i controlli sulle sovrapposizioni si appoggia a GestoreConflitti.
 */
public class GestorePrenotazioni {
    private final Archivio archivio;
    private final ArchivioRepository repository;
    private final GestoreConflitti gestoreConflitti;

    /**
- @brief Crea il gestore delle prenotazioni.
- @param archivio archivio in memoria su cui lavorare
- @param repository repository usato per salvare le modifiche
- @param gestoreConflitti oggetto che controlla le sovrapposizioni
     */
    public GestorePrenotazioni(Archivio archivio, ArchivioRepository repository, GestoreConflitti gestoreConflitti) {
        this.archivio = archivio;
        this.repository = repository;
        this.gestoreConflitti = gestoreConflitti;
    }

    /**
- @brief Restituisce le aule libere in un giorno e in una fascia oraria.
- @param data giorno da controllare
- @param inizio ora di inizio
- @param fine ora di fine
- @return aule libere, ordinate per codice
- @throws ValidazioneException se manca qualche dato o se l'ora di fine non è dopo l'ora di inizio
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, LocalTime inizio, LocalTime fine)
            throws ValidazioneException {
        return null;
    }

    /**
- @brief Crea una prenotazione non ricorrente e salva.
- @param aula aula da prenotare
- @param docente docente responsabile
- @param tipo tipo di attività
- @param denominazione nome del corso o titolo dell'attività
- @param data giorno della prenotazione
- @param oraInizio ora di inizio
- @param oraFine ora di fine
- @throws ValidazioneException se mancano dati, se gli orari non sono validi
-         o se aula o docente non sono presenti in archivio
- @throws ConflittoPrenotazioneException se l'aula o il docente sono già occupati in quella fascia
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void creaPrenotazioneSingola(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
                                        LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException {
    }

    /**
- @brief Crea una prenotazione che si ripete ogni settimana fino alla data di fine e salva.
     *
- Prima controlla che nessuna delle occorrenze abbia conflitti: se anche una sola
- si sovrappone, non viene creata nessuna prenotazione.
- @param aula aula da prenotare
- @param docente docente responsabile
- @param tipo tipo di attività
- @param denominazione nome del corso o titolo dell'attività
- @param dataInizio giorno della prima occorrenza
- @param oraInizio ora di inizio
- @param oraFine ora di fine
- @param dataFineRicorrenza ultimo giorno della ricorrenza
- @throws ValidazioneException se mancano dati, se gli orari non sono validi,
-         se la data di fine manca o è prima della data di inizio,
-         o se aula o docente non sono presenti in archivio
- @throws ConflittoPrenotazioneException se almeno una occorrenza si sovrappone a un'altra prenotazione
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void creaPrenotazioneRicorrente(Aula aula, Docente docente, TipoAttivita tipo, String denominazione,
                                          LocalDate dataInizio, LocalTime oraInizio, LocalTime oraFine,
                                          LocalDate dataFineRicorrenza)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException {
    }

    /**
- @brief Sostituisce una prenotazione con i nuovi dati, mantenendo lo stesso id e la stessa serie.
     *
- La prenotazione originale viene tolta prima del controllo dei conflitti, così non va in conflitto
- con se stessa. Se c'è un errore, viene rimessa com'era.
- @param originale prenotazione da modificare
- @param aula nuova aula
- @param docente nuovo docente
- @param tipo nuovo tipo di attività
- @param denominazione nuova denominazione
- @param data nuova data
- @param oraInizio nuova ora di inizio
- @param oraFine nuova ora di fine
- @throws ValidazioneException se originale è null o se i nuovi dati non sono validi
- @throws ConflittoPrenotazioneException se i nuovi dati si sovrappongono a un'altra prenotazione
- @throws PersistenzaException se il salvataggio su file fallisce
- @throws EntitaNonTrovataException se la prenotazione originale non è più presente in archivio
     */
    public void modificaPrenotazione(Prenotazione originale, Aula aula, Docente docente, TipoAttivita tipo,
                                     String denominazione, LocalDate data, LocalTime oraInizio, LocalTime oraFine)
            throws ValidazioneException, ConflittoPrenotazioneException, PersistenzaException, EntitaNonTrovataException {
    }

    /**
- @brief Cancella una sola prenotazione e salva.
- @param idPrenotazione id della prenotazione da cancellare
- @throws EntitaNonTrovataException se non esiste una prenotazione con quell'id
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void cancellaPrenotazioneSingola(int idPrenotazione)
            throws EntitaNonTrovataException, PersistenzaException {
    }

    /**
- @brief Cancella tutte le occorrenze di una serie ricorrente.
- @param idSerie id della serie
- @return numero di prenotazioni cancellate (il salvataggio avviene solo se è maggiore di zero)
- @throws ValidazioneException se l'id della serie non è valido (minore o uguale a zero)
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public int cancellaInteraSerie(int idSerie)
            throws ValidazioneException, PersistenzaException {
        return 0;
    }

    /**
- @brief Cancella le occorrenze di una serie a partire da una certa data (inclusa).
     *
- Le occorrenze precedenti restano in archivio.
- @param idSerie id della serie
- @param daData prima data da cancellare
- @return numero di prenotazioni cancellate (il salvataggio avviene solo se è maggiore di zero)
- @throws ValidazioneException se l'id della serie non è valido o se la data è null
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public int cancellaSerieFutura(int idSerie, LocalDate daData)
            throws ValidazioneException, PersistenzaException {
        return 0;
    }

    /**
- @brief Restituisce le prenotazioni filtrate per aula, docente e data (RF-15).
     *
- I filtri si possono combinare: un filtro null non viene applicato.
- @param filtroAula aula da usare come filtro, oppure null per tutte le aule
- @param filtroDocente docente da usare come filtro, oppure null per tutti i docenti
- @param filtroData giorno da usare come filtro, oppure null per tutte le date
- @return prenotazioni filtrate, ordinate per data e ora
     */
    public List<Prenotazione> getPrenotazioniFiltrate(Aula filtroAula, Docente filtroDocente, LocalDate filtroData) {
        return null;
    }

    private void validaParametriBase(Aula aula, Docente docente, TipoAttivita tipo, String denominazione)
            throws ValidazioneException {
    }

    private void validaDataEOrario(LocalDate data, LocalTime inizio, LocalTime fine) throws ValidazioneException {
    }

    private void verificaEsistenzaInArchivio(Aula aula, Docente docente) throws ValidazioneException {
    }
}