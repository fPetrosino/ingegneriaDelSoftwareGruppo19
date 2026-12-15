package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.ConflittoPrenotazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.model.Prenotazione;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * @brief Controlla che una nuova prenotazione non si sovrapponga a quelle già presenti.
 *
 * Un'aula non può essere occupata da due attività nello stesso momento
 * e un docente non può trovarsi in due aule contemporaneamente.
 */
public class GestoreConflitti {

    /**
     * @brief Verifica che aula e docente siano liberi nella fascia oraria indicata.
     * @param prenotazioni prenotazioni già presenti con cui fare il confronto
     * @param aula aula da prenotare
     * @param docente docente responsabile
     * @param data giorno della prenotazione
     * @param inizio ora di inizio
     * @param fine ora di fine
     * @throws ConflittoPrenotazioneException se l'aula è già occupata o il docente è già impegnato in quella fascia
     */
    public void verificaDisponibilita(List<Prenotazione> prenotazioni, Aula aula, Docente docente,
                                      LocalDate data, LocalTime inizio, LocalTime fine)
            throws ConflittoPrenotazioneException {
        for (Prenotazione p : prenotazioni) {
            if (p.siSovrappone(data, inizio, fine)) {
                if (p.getAula().equals(aula)) {
                    throw new ConflittoPrenotazioneException(
                            "Aula " + aula.getCodice() + " gia occupata il " + data +
                                    " (" + p.getOraInizio() + "-" + p.getOraFine() + ")");
                }
                if (p.getDocente().equals(docente)) {
                    throw new ConflittoPrenotazioneException(
                            "Docente " + docente.getCognome() + " gia impegnato il " + data +
                                    " (" + p.getOraInizio() + "-" + p.getOraFine() + ")");
                }
            }
        }
    }

    /**
     * @brief Controlla se un'aula è libera in un giorno e in una fascia oraria.
     *
     * A differenza di verificaDisponibilita() non considera il docente e non lancia eccezioni.
     * Viene usato nella ricerca delle aule disponibili.
     * @param prenotazioni prenotazioni già presenti
     * @param aula aula da controllare
     * @param data giorno da controllare
     * @param inizio ora di inizio
     * @param fine ora di fine
     * @return true se l'aula non ha prenotazioni sovrapposte
     */
    public boolean isAulaLibera(List<Prenotazione> prenotazioni, Aula aula,
                              LocalDate data, LocalTime inizio, LocalTime fine) {
        for (Prenotazione p : prenotazioni) {
            if (p.siSovrappone(data, inizio, fine) && p.getAula().equals(aula)) {
                return false;
            }
        }
        return true;
    }
}
