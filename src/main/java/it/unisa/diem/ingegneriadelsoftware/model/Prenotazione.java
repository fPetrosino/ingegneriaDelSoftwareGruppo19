package it.unisa.diem.ingegneriadelsoftware.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

/**
 * @brief Rappresenta la prenotazione di un'aula da parte di un docente in un giorno e una fascia oraria.
 *
 * Se la prenotazione fa parte di una ricorrenza settimanale, ogni settimana corrisponde
 * a un oggetto Prenotazione diverso, collegato alla stessa SerieRicorrente.
 * Le prenotazioni si ordinano per data e ora.
 */
public class Prenotazione implements Comparable<Prenotazione> {
    private static int prossimoId = 1;
    private final int id;
    private final Aula aula;
    private final Docente docente;
    private final TipoAttivita tipoAttivita;
    private final String denominazione;
    private final LocalDate data;
    private final LocalTime oraInizio;
    private final LocalTime oraFine;
    private final SerieRicorrente serieRicorrente;

    /**
     * @brief Crea una nuova prenotazione assegnandole automaticamente il prossimo id libero.
     * @param aula aula prenotata
     * @param docente docente responsabile
     * @param tipoAttivita tipo di attività
     * @param denominazione nome del corso o titolo dell'attività
     * @param data giorno della prenotazione
     * @param oraInizio ora di inizio
     * @param oraFine ora di fine
     * @param serieRicorrente serie a cui appartiene, oppure null se è una prenotazione singola
     */
    public Prenotazione(Aula aula, Docente docente, TipoAttivita tipoAttivita,
                        String denominazione, LocalDate data, LocalTime oraInizio,
                        LocalTime oraFine, SerieRicorrente serieRicorrente) {
        this(prossimoId++, aula, docente, tipoAttivita, denominazione,
                data, oraInizio, oraFine, serieRicorrente);
    }

    /**
     * @brief Crea una prenotazione con un id già noto.
     *
     * Si usa quando le prenotazioni vengono ricaricate dal file o modificate, per mantenere lo stesso id.
     * Il contatore degli id viene aggiornato per non creare duplicati.
     * @param id identificativo della prenotazione
     * @param aula aula prenotata
     * @param docente docente responsabile
     * @param tipoAttivita tipo di attività
     * @param denominazione nome del corso o titolo dell'attività
     * @param data giorno della prenotazione
     * @param oraInizio ora di inizio
     * @param oraFine ora di fine
     * @param serieRicorrente serie a cui appartiene, oppure null se è una prenotazione singola
     */
    public Prenotazione(int id, Aula aula, Docente docente, TipoAttivita tipoAttivita,
                        String denominazione, LocalDate data, LocalTime oraInizio,
                        LocalTime oraFine, SerieRicorrente serieRicorrente) {
        this.id = id;
        if (id >= prossimoId) {
            prossimoId = id + 1;
        }
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita;
        this.denominazione = denominazione;
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
        this.serieRicorrente = serieRicorrente;
    }

    /**
     * @brief Controlla se questa prenotazione si sovrappone a una fascia oraria in un certo giorno.
     *
     * Due fasce si sovrappongono se sono nello stesso giorno e una inizia prima che l'altra finisca.
     * Se una finisce esattamente quando l'altra inizia non c'è sovrapposizione.
     * @param altraData giorno da confrontare
     * @param altroInizio ora di inizio dell'altra fascia
     * @param altraFine ora di fine dell'altra fascia
     * @return true se le due fasce orarie si sovrappongono
     */
    public boolean siSovrappone(LocalDate altraData, LocalTime altroInizio, LocalTime altraFine) {
        if (!Objects.equals(this.data, altraData)) {
            return false;
        }
        return this.oraInizio.isBefore(altraFine) && altroInizio.isBefore(this.oraFine);
    }

    /**
     * @brief Restituisce l'identificativo della prenotazione.
     * @return id univoco
     */
    public int getId() { return id; }
    /**
     * @brief Restituisce l'aula prenotata.
     * @return aula
     */
    public Aula getAula() { return aula; }
    /**
     * @brief Restituisce il docente responsabile della prenotazione.
     * @return docente
     */
    public Docente getDocente() { return docente; }
    /**
     * @brief Restituisce il tipo di attività (lezione, esame, seminario, ...).
     * @return tipo di attività
     */
    public TipoAttivita getTipoAttivita() { return tipoAttivita; }
    /**
     * @brief Restituisce il nome del corso o il titolo dell'attività.
     * @return denominazione dell'attività
     */
    public String getDenominazione() { return denominazione; }
    /**
     * @brief Restituisce il giorno della prenotazione.
     * @return data
     */
    public LocalDate getData() { return data; }
    /**
     * @brief Restituisce l'ora di inizio.
     * @return ora di inizio
     */
    public LocalTime getOraInizio() { return oraInizio; }
    /**
     * @brief Restituisce l'ora di fine.
     * @return ora di fine
     */
    public LocalTime getOraFine() { return oraFine; }
    /**
     * @brief Restituisce la serie ricorrente a cui appartiene la prenotazione.
     * @return serie ricorrente, oppure null se la prenotazione è singola
     */
    public SerieRicorrente getSerieRicorrente() { return serieRicorrente; }
    /**
     * @brief Indica se la prenotazione fa parte di una ricorrenza settimanale.
     * @return true se ha una serie ricorrente associata
     */
    public boolean isRicorrente() { return serieRicorrente != null; }

    /**
     * @brief Confronta due prenotazioni per data, poi per ora di inizio, ora di fine e infine per id.
     *
     * Serve per mostrare le prenotazioni in ordine cronologico.
     * @param other prenotazione da confrontare
     * @return valore negativo, zero o positivo se questa prenotazione viene prima, è uguale o viene dopo
     */
    @Override
    public int compareTo(Prenotazione other) {
        int cmpData = this.data.compareTo(other.data);
        if (cmpData != 0) return cmpData;
        int cmpInizio = this.oraInizio.compareTo(other.oraInizio);
        if (cmpInizio != 0) return cmpInizio;
        int cmpFine = this.oraFine.compareTo(other.oraFine);
        return (cmpFine != 0) ? cmpFine : Integer.compare(this.id, other.id);
    }

    /**
     * @brief Due prenotazioni sono uguali se hanno lo stesso id.
     * @param o oggetto da confrontare
     * @return true se o è una prenotazione con lo stesso id
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prenotazione)) return false;
        Prenotazione that = (Prenotazione) o;
        return Objects.equals(id, that.id);
    }

    /**
     * @brief Calcola l'hash a partire dall'id, in modo coerente con equals().
     * @return hash della prenotazione
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
