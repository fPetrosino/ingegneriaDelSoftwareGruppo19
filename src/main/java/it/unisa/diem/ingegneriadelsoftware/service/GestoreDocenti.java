package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @brief Contiene la logica per inserire, modificare, eliminare e cercare i docenti.
 */
public class GestoreDocenti {
    private final Archivio archivio;
    private final ArchivioRepository repository;

    /**
     * @brief Crea il gestore dei docenti.
     * @param archivio archivio in memoria su cui lavorare
     * @param repository repository usato per salvare le modifiche
     */
    public GestoreDocenti(Archivio archivio, ArchivioRepository repository) {
        this.archivio = archivio;
        this.repository = repository;
    }

    /**
     * @brief Aggiunge un nuovo docente all'archivio e salva.
     * @param docente docente da inserire
     * @throws ValidazioneException se l'e-mail è vuota o senza "@", se mancano nome o cognome
     *         o se l'e-mail è già registrata
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void inserisciDocente(Docente docente) throws ValidazioneException, PersistenzaException {
        validaDocente(docente);
        String key = docente.getEmail().trim().toLowerCase();
        if (archivio.getDocenti().containsKey(key)) {
            throw new ValidazioneException("Docente gia registrato con email: " + docente.getEmail());
        }
        archivio.getDocenti().put(key, docente);
        repository.salva(archivio);
    }

    /**
     * @brief Aggiorna nome e cognome di un docente esistente e salva.
     * @param email e-mail del docente da modificare
     * @param nome nuovo nome
     * @param cognome nuovo cognome
     * @throws EntitaNonTrovataException se l'e-mail è vuota o non corrisponde a nessun docente
     * @throws ValidazioneException se nome o cognome sono vuoti
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void modificaDocente(String email, String nome, String cognome)
            throws EntitaNonTrovataException, ValidazioneException, PersistenzaException {
        if (email == null || email.trim().isEmpty()) {
            throw new EntitaNonTrovataException("Email docente non specificata");
        }
        Docente docente = archivio.getDocenti().get(email.trim().toLowerCase());
        if (docente == null) {
            throw new EntitaNonTrovataException("Docente non trovato con email: " + email);
        }
        validaNomeCognome(nome, cognome);
        docente.setNome(nome.trim());
        docente.setCognome(cognome.trim());
        repository.salva(archivio);
    }

    /**
     * @brief Elimina un docente e tutte le sue prenotazioni, poi salva.
     * @param email e-mail del docente da eliminare
     * @throws EntitaNonTrovataException se l'e-mail è vuota o non corrisponde a nessun docente
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void eliminaDocente(String email) throws EntitaNonTrovataException, PersistenzaException {
        if (email == null || email.trim().isEmpty()) {
            throw new EntitaNonTrovataException("Email docente non specificata");
        }
        Docente rimosso = archivio.getDocenti().remove(email.trim().toLowerCase());
        if (rimosso == null) {
            throw new EntitaNonTrovataException("Docente non trovato con email: " + email);
        }
        archivio.getPrenotazioni().removeIf(p -> p.getDocente().equals(rimosso));
        repository.salva(archivio);
    }

    /**
     * @brief Restituisce tutti i docenti ordinati per cognome e nome.
     * @return lista ordinata dei docenti
     */
    public List<Docente> getDocentiOrdinati() {
        return archivio.getDocenti().values().stream()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * @brief Cerca i docenti il cui cognome o e-mail contiene il testo indicato.
     *
     * La ricerca non distingue maiuscole e minuscole.
     * @param cognomeoEmail testo da cercare (se null o vuoto restituisce tutti i docenti)
     * @return lista dei docenti trovati, ordinata per cognome e nome
     */
    public List<Docente> cercaDocenti(String cognomeoEmail) {
        String testo = (cognomeoEmail == null) ? "" : cognomeoEmail.trim().toLowerCase();
        return archivio.getDocenti().values().stream()
                .filter(d -> testo.isEmpty()
                        || (d.getCognome() != null && d.getCognome().toLowerCase().contains(testo))
                        || (d.getEmail() != null && d.getEmail().toLowerCase().contains(testo)))
                .sorted()
                .collect(Collectors.toList());
    }

    private void validaDocente(Docente docente) throws ValidazioneException {
        if (docente == null) throw new ValidazioneException("Docente nullo");
        if (docente.getEmail() == null || docente.getEmail().trim().isEmpty() || !docente.getEmail().contains("@")) {
            throw new ValidazioneException("E-mail istituzionale non valida");
        }
        validaNomeCognome(docente.getNome(), docente.getCognome());
    }

    private void validaNomeCognome(String nome, String cognome) throws ValidazioneException {
        if (nome == null || nome.trim().isEmpty()) throw new ValidazioneException("Il nome e obbligatorio");
        if (cognome == null || cognome.trim().isEmpty()) throw new ValidazioneException("Il cognome e obbligatorio");
    }
}
