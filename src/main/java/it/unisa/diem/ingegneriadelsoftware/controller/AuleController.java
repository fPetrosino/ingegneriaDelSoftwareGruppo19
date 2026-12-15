package it.unisa.diem.ingegneriadelsoftware.controller;

import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreAule;

import java.util.List;

/**
 * @brief Controller che collega la vista delle aule al GestoreAule.
 *
 * Converte i dati inseriti dall'utente (testo) nei tipi corretti e avvisa le altre
 * schermate quando le aule vengono modificate.
 */
public class AuleController {
    private final GestoreAule gestoreAule;
    private Runnable onDatiModificati;

    /**
     * @brief Crea il controller delle aule.
     * @param gestoreAule gestore a cui vengono passate le operazioni sulle aule
     */
    public AuleController(GestoreAule gestoreAule) {
        this.gestoreAule = gestoreAule;
    }

    /**
     * @brief Imposta l'azione da eseguire dopo ogni inserimento, modifica o eliminazione di un'aula.
     *
     * Serve ad esempio per aggiornare la schermata delle prenotazioni.
     * @param onDatiModificati azione da eseguire, può essere null
     */
    public void setOnDatiModificati(Runnable onDatiModificati) {
        this.onDatiModificati = onDatiModificati;
    }

    /**
     * @brief Restituisce tutte le aule registrate.
     * @return lista delle aule ordinata per codice
     */
    public List<Aula> getTutteAule() {
        return gestoreAule.getTutteAule();
    }

    /**
     * @brief Cerca le aule con i criteri inseriti nella barra di ricerca (RF-05).
     *
     * Ogni campo lasciato vuoto non viene usato come filtro.
     * @param codiceoNome testo da cercare nel codice o nel nome
     * @param edificio nome dell'edificio da cercare (basta anche solo una parte del nome)
     * @param piano piano scritto dall'utente
     * @param capienzaMin capienza minima scritta dall'utente
     * @return lista delle aule che rispettano tutti i criteri
     * @throws DominioException se piano o capienza minima non sono numeri interi
     *         o se la capienza minima è negativa
     */
    public List<Aula> cercaAule(String codiceoNome, String edificio, String piano, String capienzaMin) throws DominioException {
        Integer pianoNumero = convertiInInteroFacoltativo(piano, "piano");
        Integer capMin = convertiInInteroFacoltativo(capienzaMin, "capienza minima");
        return gestoreAule.cercaAule(codiceoNome, edificio, pianoNumero, capMin);
    }

    /**
     * @brief Inserisce una nuova aula a partire dai dati del form.
     * @param codice codice identificativo dell'aula
     * @param nome nome dell'aula
     * @param edificio edificio in cui si trova l'aula
     * @param pianoTesto piano, come testo da convertire in intero
     * @param capienzaTesto capienza, come testo da convertire in intero
     * @throws DominioException se piano o capienza non sono numeri, se i dati non sono validi,
     *         se il codice è già usato o se il salvataggio su file fallisce
     */
    public void inserisciAula(String codice, String nome, String edificio, String pianoTesto, String capienzaTesto) throws DominioException {
        int piano = convertiInIntero(pianoTesto, "piano");
        int capienza = convertiInIntero(capienzaTesto, "capienza");
        gestoreAule.inserisciAula(new Aula(codice, nome, edificio, piano, capienza));
        notificaModifica();
    }

    /**
     * @brief Modifica i dati di un'aula esistente (il codice non si può cambiare).
     * @param codice codice dell'aula da modificare
     * @param nome nuovo nome
     * @param edificio nuovo edificio
     * @param pianoTesto nuovo piano, come testo
     * @param capienzaTesto nuova capienza, come testo
     * @throws DominioException se l'aula non esiste, se i dati non sono validi
     *         o se il salvataggio su file fallisce
     */
    public void modificaAula(String codice, String nome, String edificio, String pianoTesto, String capienzaTesto) throws DominioException {
        int piano = convertiInIntero(pianoTesto, "piano");
        int capienza = convertiInIntero(capienzaTesto, "capienza");
        gestoreAule.modificaAula(codice, nome, edificio, piano, capienza);
        notificaModifica();
    }

    /**
     * @brief Elimina un'aula insieme a tutte le sue prenotazioni.
     * @param codice codice dell'aula da eliminare
     * @throws DominioException se l'aula non esiste o se il salvataggio su file fallisce
     */
    public void eliminaAula(String codice) throws DominioException {
        gestoreAule.eliminaAula(codice);
        notificaModifica();
    }

    private int convertiInIntero(String valore, String campo) throws DominioException {
        try {
            return Integer.parseInt(valore.trim());
        } catch (Exception e) {
            throw new DominioException("Valore non valido per il campo " + campo);
        }
    }

    private Integer convertiInInteroFacoltativo(String valore, String campo) throws DominioException {
        if (valore == null || valore.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(valore.trim());
        } catch (NumberFormatException e) {
            throw new DominioException("Il campo " + campo + " deve essere un numero intero");
        }
    }

    private void notificaModifica() {
        if (onDatiModificati != null) {
            onDatiModificati.run();
        }
    }
}
