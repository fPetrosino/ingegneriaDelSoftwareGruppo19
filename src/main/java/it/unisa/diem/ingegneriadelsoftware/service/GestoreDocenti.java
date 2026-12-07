package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.util.List;

/**
- @brief Contiene la logica per inserire, modificare, eliminare e cercare i docenti.
 */
public class GestoreDocenti {
    private final Archivio archivio;
    private final ArchivioRepository repository;

    /**
- @brief Crea il gestore dei docenti.
- @param archivio archivio in memoria su cui lavorare
- @param repository repository usato per salvare le modifiche
     */
    public GestoreDocenti(Archivio archivio, ArchivioRepository repository) {
        this.archivio = archivio;
        this.repository = repository;
    }

    /**
- @brief Aggiunge un nuovo docente all'archivio e salva.
- @param docente docente da inserire
- @throws ValidazioneException se l'e-mail è vuota o senza "@", se mancano nome o cognome
-         o se l'e-mail è già registrata
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void inserisciDocente(Docente docente) throws ValidazioneException, PersistenzaException {
    }

    /**
- @brief Aggiorna nome e cognome di un docente esistente e salva.
- @param email e-mail del docente da modificare
- @param nome nuovo nome
- @param cognome nuovo cognome
- @throws EntitaNonTrovataException se l'e-mail è vuota o non corrisponde a nessun docente
- @throws ValidazioneException se nome o cognome sono vuoti
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void modificaDocente(String email, String nome, String cognome)
            throws EntitaNonTrovataException, ValidazioneException, PersistenzaException {
    }

    /**
- @brief Elimina un docente e tutte le sue prenotazioni, poi salva.
- @param email e-mail del docente da eliminare
- @throws EntitaNonTrovataException se l'e-mail è vuota o non corrisponde a nessun docente
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void eliminaDocente(String email) throws EntitaNonTrovataException, PersistenzaException {
    }

    /**
- @brief Restituisce tutti i docenti ordinati per cognome e nome.
- @return lista ordinata dei docenti
     */
    public List<Docente> getDocentiOrdinati() {
        return null;
    }

    /**
- @brief Cerca i docenti il cui cognome o e-mail contiene il testo indicato.
     *
- La ricerca non distingue maiuscole e minuscole.
- @param cognomeoEmail testo da cercare (se null o vuoto restituisce tutti i docenti)
- @return lista dei docenti trovati, ordinata per cognome e nome
     */
    public List<Docente> cercaDocenti(String cognomeoEmail) {
        return null;
    }

    private void validaDocente(Docente docente) throws ValidazioneException {
    }

    private void validaNomeCognome(String nome, String cognome) throws ValidazioneException {
    }
}