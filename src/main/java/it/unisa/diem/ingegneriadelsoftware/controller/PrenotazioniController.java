package it.unisa.diem.ingegneriadelsoftware.controller;

import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.model.Prenotazione;
import it.unisa.diem.ingegneriadelsoftware.model.TipoAttivita;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreAule;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreDocenti;
import it.unisa.diem.ingegneriadelsoftware.service.GestorePrenotazioni;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * @brief Controller che collega la vista delle prenotazioni ai gestori.
 *
 * Converte gli orari scritti dall'utente (formato HH:MM) in LocalTime e decide
 * se creare una prenotazione singola o ricorrente.
 */
public class PrenotazioniController {
    private final GestorePrenotazioni gestorePrenotazioni;
    private final GestoreAule gestoreAule;
    private final GestoreDocenti gestoreDocenti;

    /**
     * @brief Crea il controller delle prenotazioni.
     * @param gestorePrenotazioni gestore delle prenotazioni
     * @param gestoreAule gestore delle aule, usato per riempire i menu di scelta
     * @param gestoreDocenti gestore dei docenti, usato per riempire i menu di scelta
     */
    public PrenotazioniController(GestorePrenotazioni gestorePrenotazioni, GestoreAule gestoreAule, GestoreDocenti gestoreDocenti) {
        this.gestorePrenotazioni = gestorePrenotazioni;
        this.gestoreAule = gestoreAule;
        this.gestoreDocenti = gestoreDocenti;
    }

    /**
     * @brief Restituisce tutte le aule, per i menu di scelta e i filtri.
     * @return lista delle aule ordinata per codice
     */
    public List<Aula> getTutteAule() {
        return gestoreAule.getTutteAule();
    }

    /**
     * @brief Restituisce tutti i docenti, per i menu di scelta e i filtri.
     * @return lista dei docenti ordinata per cognome e nome
     */
    public List<Docente> getTuttiDocenti() {
        return gestoreDocenti.getDocentiOrdinati();
    }

    /**
     * @brief Restituisce le prenotazioni filtrate per aula, docente e data (RF-15).
     * @param aula aula da usare come filtro, oppure null per non filtrare
     * @param docente docente da usare come filtro, oppure null per non filtrare
     * @param data giorno da usare come filtro, oppure null per non filtrare
     * @return prenotazioni ordinate per data e ora
     */
    public List<Prenotazione> getPrenotazioniFiltrate(Aula aula, Docente docente, LocalDate data) {
        return gestorePrenotazioni.getPrenotazioniFiltrate(aula, docente, data);
    }

    /**
     * @brief Cerca le aule libere in un giorno e in una fascia oraria.
     * @param data giorno da controllare
     * @param oraInizioStr ora di inizio nel formato HH:MM
     * @param oraFineStr ora di fine nel formato HH:MM
     * @return aule che non hanno prenotazioni sovrapposte in quella fascia
     * @throws DominioException se gli orari non sono nel formato corretto
     *         o se l'ora di fine non è successiva a quella di inizio
     */
    public List<Aula> cercaAuleDisponibili(LocalDate data, String oraInizioStr, String oraFineStr) throws DominioException {
        LocalTime inizio = convertiInOra(oraInizioStr, "inizio");
        LocalTime fine = convertiInOra(oraFineStr, "fine");
        return gestorePrenotazioni.cercaAuleDisponibili(data, inizio, fine);
    }

    /**
     * @brief Crea una nuova prenotazione, singola o con ricorrenza settimanale.
     * @param aula aula da prenotare
     * @param docente docente responsabile
     * @param tipo tipo di attività (lezione, esame, ...)
     * @param denominazione nome del corso o titolo dell'attività
     * @param data giorno della prenotazione (o della prima occorrenza se ricorrente)
     * @param oraInizioStr ora di inizio nel formato HH:MM
     * @param oraFineStr ora di fine nel formato HH:MM
     * @param ricorrente true se la prenotazione si ripete ogni settimana
     * @param dataFineRicorrenza ultimo giorno della ricorrenza (usato solo se ricorrente)
     * @throws DominioException se i dati non sono validi, se c'è una sovrapposizione
     *         con un'altra prenotazione o se il salvataggio su file fallisce
     */
    public void salvaPrenotazione(Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDate data, String oraInizioStr, String oraFineStr, boolean ricorrente, LocalDate dataFineRicorrenza) throws DominioException {
        LocalTime inizio = convertiInOra(oraInizioStr, "inizio");
        LocalTime fine = convertiInOra(oraFineStr, "fine");
        if (ricorrente) {
            gestorePrenotazioni.creaPrenotazioneRicorrente(
                    aula, docente, tipo, denominazione, data, inizio, fine, dataFineRicorrenza);
        } else {
            gestorePrenotazioni.creaPrenotazioneSingola(
                    aula, docente, tipo, denominazione, data, inizio, fine);
        }
    }

    /**
     * @brief Modifica una prenotazione esistente con i nuovi dati.
     * @param originale prenotazione da modificare
     * @param aula nuova aula
     * @param docente nuovo docente
     * @param tipo nuovo tipo di attività
     * @param denominazione nuova denominazione
     * @param data nuova data
     * @param oraInizioStr nuova ora di inizio nel formato HH:MM
     * @param oraFineStr nuova ora di fine nel formato HH:MM
     * @throws DominioException se i dati non sono validi, se la prenotazione non esiste più,
     *         se c'è una sovrapposizione o se il salvataggio su file fallisce
     */
    public void modificaPrenotazione(Prenotazione originale, Aula aula, Docente docente, TipoAttivita tipo, String denominazione, LocalDate data, String oraInizioStr, String oraFineStr) throws DominioException {
        LocalTime inizio = convertiInOra(oraInizioStr, "inizio");
        LocalTime fine = convertiInOra(oraFineStr, "fine");
        gestorePrenotazioni.modificaPrenotazione(originale, aula, docente, tipo,
                denominazione, data, inizio, fine);
    }

    /**
     * @brief Cancella solo la prenotazione selezionata.
     * @param prenotazione prenotazione da cancellare
     * @throws DominioException se non è stata selezionata nessuna prenotazione, se non esiste
     *         o se il salvataggio su file fallisce
     */
    public void cancellaSingola(Prenotazione prenotazione) throws DominioException {
        if (prenotazione == null) {
            throw new DominioException("Selezionare una prenotazione da cancellare");
        }
        gestorePrenotazioni.cancellaPrenotazioneSingola(prenotazione.getId());
    }

    /**
     * @brief Cancella la prenotazione selezionata e tutte le occorrenze successive della sua serie.
     *
     * Le occorrenze con data precedente restano in archivio.
     * @param prenotazione occorrenza da cui iniziare la cancellazione
     * @return numero di prenotazioni cancellate
     * @throws DominioException se non è stata selezionata nessuna prenotazione, se non fa parte
     *         di una serie ricorrente o se il salvataggio su file fallisce
     */
    public int cancellaSerieFutura(Prenotazione prenotazione) throws DominioException {
        if (prenotazione == null) {
            throw new DominioException("Selezionare una prenotazione da cancellare");
        }
        if (!prenotazione.isRicorrente()) {
            throw new DominioException("La prenotazione selezionata non fa parte di una serie ricorrente");
        }
        return gestorePrenotazioni.cancellaSerieFutura(
                prenotazione.getSerieRicorrente().getIdSerie(), prenotazione.getData());
    }

    /**
     * @brief Cancella tutte le occorrenze della serie a cui appartiene la prenotazione.
     * @param prenotazione una qualsiasi occorrenza della serie
     * @return numero di prenotazioni cancellate
     * @throws DominioException se la prenotazione è null o non fa parte di una serie ricorrente,
     *         oppure se il salvataggio su file fallisce
     */
    public int cancellaInteraSerie(Prenotazione prenotazione) throws DominioException {
        if (prenotazione == null || !prenotazione.isRicorrente()) {
            throw new DominioException("La prenotazione selezionata non fa parte di una serie ricorrente");
        }
        return gestorePrenotazioni.cancellaInteraSerie(
                prenotazione.getSerieRicorrente().getIdSerie());
    }

    private LocalTime convertiInOra(String testo, String etichetta) throws DominioException {
        try {
            return LocalTime.parse(testo.trim());
        } catch (DateTimeParseException | NullPointerException e) {
            throw new DominioException("Formato ora " + etichetta + " non valido (usa HH:MM, es. 09:00)");
        }
    }
}
