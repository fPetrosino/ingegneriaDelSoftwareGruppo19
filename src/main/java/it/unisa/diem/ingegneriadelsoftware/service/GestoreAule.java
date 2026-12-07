package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.util.List;

/**
- @brief Contiene la logica per inserire, modificare, eliminare e cercare le aule.
 *
- Prima di ogni operazione controlla che i dati siano validi e dopo ogni modifica salva l'archivio.
 */
public class GestoreAule {
    private final Archivio archivio;
    private final ArchivioRepository repository;

    /**
- @brief Crea il gestore delle aule.
- @param archivio archivio in memoria su cui lavorare
- @param repository repository usato per salvare le modifiche
     */
    public GestoreAule(Archivio archivio, ArchivioRepository repository) {
        this.archivio = archivio;
        this.repository = repository;
    }

    /**
- @brief Aggiunge una nuova aula all'archivio e salva.
- @param aula aula da inserire
- @throws ValidazioneException se mancano codice, nome o edificio, se la capienza non è positiva
-         o se esiste già un'aula con lo stesso codice
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void inserisciAula(Aula aula) throws ValidazioneException, PersistenzaException {
    }

    /**
- @brief Aggiorna nome, edificio, piano e capienza di un'aula esistente e salva.
- @param codice codice dell'aula da modificare
- @param nome nuovo nome
- @param edificio nuovo edificio
- @param piano nuovo piano
- @param capienza nuova capienza
- @throws EntitaNonTrovataException se il codice è vuoto o non corrisponde a nessuna aula
- @throws ValidazioneException se nome o edificio sono vuoti o la capienza non è positiva
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void modificaAula(String codice, String nome, String edificio, int piano, int capienza)
            throws EntitaNonTrovataException, ValidazioneException, PersistenzaException {
    }

    /**
- @brief Elimina un'aula e tutte le prenotazioni che la riguardano, poi salva.
- @param codice codice dell'aula da eliminare
- @throws EntitaNonTrovataException se il codice è vuoto o non corrisponde a nessuna aula
- @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void eliminaAula(String codice) throws EntitaNonTrovataException, PersistenzaException {
    }

    /**
- @brief Restituisce tutte le aule.
- @return lista delle aule ordinata per codice
     */
    public List<Aula> getTutteAule() {
        return null;
    }

    /**
- @brief Cerca le aule per codice o nome, edificio, piano e capienza minima (RF-05).
     *
- I criteri si possono combinare: un criterio vuoto (null o stringa vuota) non filtra.
- La ricerca sul testo e sull'edificio non distingue maiuscole e minuscole.
- @param codiceoNome testo da cercare nel codice o nel nome
- @param edificio nome dell'edificio da cercare (basta anche solo una parte del nome)
- @param piano piano esatto dell'aula
- @param capienzaMin capienza minima richiesta
- @return lista delle aule trovate, ordinata per codice
- @throws ValidazioneException se la capienza minima è negativa
     */
    public List<Aula> cercaAule(String codiceoNome, String edificio, Integer piano, Integer capienzaMin)
            throws ValidazioneException {
        return null;
    }

    private void validaAula(Aula aula) throws ValidazioneException {
    }

    private void validaCampiModifica(String nome, String edificio, int capienza) throws ValidazioneException {
    }
}