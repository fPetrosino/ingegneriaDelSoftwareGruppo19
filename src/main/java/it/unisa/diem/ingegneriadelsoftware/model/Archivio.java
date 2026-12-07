package it.unisa.diem.ingegneriadelsoftware.model;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @brief Contiene in memoria tutti i dati del dipartimento: aule, docenti e prenotazioni.
 *
 * Aule e docenti sono salvati in mappe che hanno come chiave il codice dell'aula
 * e l'e-mail del docente in minuscolo, così la ricerca non dipende da maiuscole e minuscole.
 */
public class Archivio {
    private final Map<String, Aula> aule = new LinkedHashMap<>();
    private final Map<String, Docente> docenti = new LinkedHashMap<>();
    private final List<Prenotazione> prenotazioni = new ArrayList<>();

    /**
     * @brief Restituisce la mappa delle aule.
     * @return mappa codice (in minuscolo) -> aula
     */
    public Map<String, Aula> getAule() { return aule; }
    /**
     * @brief Restituisce la mappa dei docenti.
     * @return mappa e-mail (in minuscolo) -> docente
     */
    public Map<String, Docente> getDocenti() { return docenti; }
    /**
     * @brief Restituisce la lista di tutte le prenotazioni.
     * @return lista delle prenotazioni
     */
    public List<Prenotazione> getPrenotazioni() { return prenotazioni; }
}
