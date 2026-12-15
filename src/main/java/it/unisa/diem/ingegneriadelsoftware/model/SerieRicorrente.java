package it.unisa.diem.ingegneriadelsoftware.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Descrive una ricorrenza settimanale: dalla data di inizio alla data di fine,
 *        la prenotazione si ripete ogni 7 giorni.
 *
 * Tutte le occorrenze della stessa serie condividono questo oggetto, così è possibile
 * cancellarle insieme.
 */
public class SerieRicorrente {
    private static int prossimoIdSerie = 1;
    private final int idSerie;
    private final LocalDate dataInizio;
    private final LocalDate dataFine;

    /**
     * @brief Crea una nuova serie assegnandole automaticamente il prossimo id libero.
     * @param dataInizio giorno della prima occorrenza
     * @param dataFine ultimo giorno in cui può esserci un'occorrenza
     */
    public SerieRicorrente(LocalDate dataInizio, LocalDate dataFine) {
        this(prossimoIdSerie++, dataInizio, dataFine);
    }

    /**
     * @brief Crea una serie con un id già noto (usato quando si ricaricano i dati dal file).
     * @param idSerie identificativo della serie
     * @param dataInizio giorno della prima occorrenza
     * @param dataFine ultimo giorno in cui può esserci un'occorrenza
     */
    public SerieRicorrente(int idSerie, LocalDate dataInizio, LocalDate dataFine) {
        this.idSerie = idSerie;
        if (idSerie >= prossimoIdSerie) {
            prossimoIdSerie = idSerie + 1;
        }
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
    }

    /**
     * @brief Restituisce l'identificativo della serie.
     * @return id della serie
     */
    public int getIdSerie() { return idSerie; }
    /**
     * @brief Restituisce la data della prima occorrenza.
     * @return data di inizio della serie
     */
    public LocalDate getDataInizio() { return dataInizio; }
    /**
     * @brief Restituisce la data di fine della ricorrenza.
     * @return data di fine della serie
     */
    public LocalDate getDataFine() { return dataFine; }

    /**
     * @brief Calcola tutte le date della serie, una per settimana, dalla data di inizio alla data di fine.
     * @return lista delle date (vuota se le date mancano o se la fine è prima dell'inizio)
     */
    public List<LocalDate> generaDateOccorrenze() {
        List<LocalDate> date = new ArrayList<>();
        if (dataInizio == null || dataFine == null || dataFine.isBefore(dataInizio)) {
            return date;
        }
        LocalDate corrente = dataInizio;
        while (!corrente.isAfter(dataFine)) {
            date.add(corrente);
            corrente = corrente.plusWeeks(1);
        }
        return date;
    }
}
