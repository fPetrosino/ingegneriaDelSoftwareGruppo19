package it.unisa.diem.ingegneriadelsoftware.controller;

import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreDocenti;

import java.util.List;

/**
 * @brief Controller che collega la vista dei docenti al GestoreDocenti.
 */
public class DocentiController {
    private final GestoreDocenti gestoreDocenti;
    private Runnable onDatiModificati;

    /**
     * @brief Crea il controller dei docenti.
     * @param gestoreDocenti gestore a cui vengono passate le operazioni sui docenti
     */
    public DocentiController(GestoreDocenti gestoreDocenti) {
        this.gestoreDocenti = gestoreDocenti;
    }

    /**
     * @brief Imposta l'azione da eseguire dopo ogni inserimento, modifica o eliminazione di un docente.
     * @param onDatiModificati azione da eseguire, può essere null
     */
    public void setOnDatiModificati(Runnable onDatiModificati) {
        this.onDatiModificati = onDatiModificati;
    }

    /**
     * @brief Restituisce tutti i docenti registrati.
     * @return lista dei docenti ordinata per cognome e nome
     */
    public List<Docente> getDocentiOrdinati() {
        return gestoreDocenti.getDocentiOrdinati();
    }

    /**
     * @brief Cerca i docenti per cognome o e-mail.
     * @param cognomeoEmail testo da cercare (se vuoto restituisce tutti i docenti)
     * @return lista dei docenti trovati, ordinata per cognome e nome
     */
    public List<Docente> cercaDocenti(String cognomeoEmail) {
        return gestoreDocenti.cercaDocenti(cognomeoEmail);
    }

    /**
     * @brief Inserisce un nuovo docente.
     * @param email e-mail istituzionale, usata come identificativo
     * @param nome nome del docente
     * @param cognome cognome del docente
     * @throws DominioException se i dati non sono validi, se l'e-mail è già registrata
     *         o se il salvataggio su file fallisce
     */
    public void inserisciDocente(String email, String nome, String cognome) throws DominioException {
        gestoreDocenti.inserisciDocente(new Docente(email, nome, cognome));
        notificaModifica();
    }

    /**
     * @brief Modifica nome e cognome di un docente esistente (l'e-mail non si può cambiare).
     * @param email e-mail del docente da modificare
     * @param nome nuovo nome
     * @param cognome nuovo cognome
     * @throws DominioException se il docente non esiste, se i dati non sono validi
     *         o se il salvataggio su file fallisce
     */
    public void modificaDocente(String email, String nome, String cognome) throws DominioException {
        gestoreDocenti.modificaDocente(email, nome, cognome);
        notificaModifica();
    }

    /**
     * @brief Elimina un docente insieme a tutte le sue prenotazioni.
     * @param email e-mail del docente da eliminare
     * @throws DominioException se il docente non esiste o se il salvataggio su file fallisce
     */
    public void eliminaDocente(String email) throws DominioException {
        gestoreDocenti.eliminaDocente(email);
        notificaModifica();
    }

    private void notificaModifica() {
        if (onDatiModificati != null) {
            onDatiModificati.run();
        }
    }
}
