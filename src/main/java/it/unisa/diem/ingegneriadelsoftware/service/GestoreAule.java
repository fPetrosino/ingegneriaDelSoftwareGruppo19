package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.exceptions.EntitaNonTrovataException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.exceptions.ValidazioneException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @brief Contiene la logica per inserire, modificare, eliminare e cercare le aule.
 *
 * Prima di ogni operazione controlla che i dati siano validi e dopo ogni modifica salva l'archivio.
 */
public class GestoreAule {
    private final Archivio archivio;
    private final ArchivioRepository repository;

    /**
     * @brief Crea il gestore delle aule.
     * @param archivio archivio in memoria su cui lavorare
     * @param repository repository usato per salvare le modifiche
     */
    public GestoreAule(Archivio archivio, ArchivioRepository repository) {
        this.archivio = archivio;
        this.repository = repository;
    }

    /**
     * @brief Aggiunge una nuova aula all'archivio e salva.
     * @param aula aula da inserire
     * @throws ValidazioneException se mancano codice, nome o edificio, se la capienza non è positiva
     *         o se esiste già un'aula con lo stesso codice
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void inserisciAula(Aula aula) throws ValidazioneException, PersistenzaException {
        validaAula(aula);
        String key = aula.getCodice().trim().toLowerCase();
        if (archivio.getAule().containsKey(key)) {
            throw new ValidazioneException("Esiste gia un'aula con codice: " + aula.getCodice());
        }
        archivio.getAule().put(key, aula);
        repository.salva(archivio);
    }

    /**
     * @brief Aggiorna nome, edificio, piano e capienza di un'aula esistente e salva.
     * @param codice codice dell'aula da modificare
     * @param nome nuovo nome
     * @param edificio nuovo edificio
     * @param piano nuovo piano
     * @param capienza nuova capienza
     * @throws EntitaNonTrovataException se il codice è vuoto o non corrisponde a nessuna aula
     * @throws ValidazioneException se nome o edificio sono vuoti o la capienza non è positiva
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void modificaAula(String codice, String nome, String edificio, int piano, int capienza)
            throws EntitaNonTrovataException, ValidazioneException, PersistenzaException {
        if (codice == null || codice.trim().isEmpty()) {
            throw new EntitaNonTrovataException("Codice aula non specificato");
        }
        Aula aula = archivio.getAule().get(codice.trim().toLowerCase());
        if (aula == null) {
            throw new EntitaNonTrovataException("Aula non trovata con codice: " + codice);
        }
        validaCampiModifica(nome, edificio, capienza);
        aula.setNome(nome.trim());
        aula.setEdificio(edificio.trim());
        aula.setPiano(piano);
        aula.setCapienza(capienza);
        repository.salva(archivio);
    }

    /**
     * @brief Elimina un'aula e tutte le prenotazioni che la riguardano, poi salva.
     * @param codice codice dell'aula da eliminare
     * @throws EntitaNonTrovataException se il codice è vuoto o non corrisponde a nessuna aula
     * @throws PersistenzaException se il salvataggio su file fallisce
     */
    public void eliminaAula(String codice) throws EntitaNonTrovataException, PersistenzaException {
        if (codice == null || codice.trim().isEmpty()) {
            throw new EntitaNonTrovataException("Codice aula non specificato");
        }
        Aula rimossa = archivio.getAule().remove(codice.trim().toLowerCase());
        if (rimossa == null) {
            throw new EntitaNonTrovataException("Aula non trovata con codice: " + codice);
        }
        archivio.getPrenotazioni().removeIf(p -> p.getAula().equals(rimossa));
        repository.salva(archivio);
    }

    /**
     * @brief Restituisce tutte le aule.
     * @return lista delle aule ordinata per codice
     */
    public List<Aula> getTutteAule() {
        return archivio.getAule().values().stream()
                .sorted(Comparator.comparing(Aula::getCodice, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    /**
     * @brief Cerca le aule per codice o nome, edificio, piano e capienza minima (RF-05).
     *
     * I criteri si possono combinare: un criterio vuoto (null o stringa vuota) non filtra.
     * La ricerca sul testo e sull'edificio non distingue maiuscole e minuscole.
     * @param codiceoNome testo da cercare nel codice o nel nome
     * @param edificio nome dell'edificio da cercare (basta anche solo una parte del nome)
     * @param piano piano esatto dell'aula
     * @param capienzaMin capienza minima richiesta
     * @return lista delle aule trovate, ordinata per codice
     * @throws ValidazioneException se la capienza minima è negativa
     */
    public List<Aula> cercaAule(String codiceoNome, String edificio, Integer piano, Integer capienzaMin)
            throws ValidazioneException {
        int minCap = 0;
        if (capienzaMin != null) {
            if (capienzaMin < 0) {
                throw new ValidazioneException("La capienza minima non puo essere negativa");
            }
            minCap = capienzaMin;
        }
        String testo = (codiceoNome == null) ? "" : codiceoNome.trim().toLowerCase();
        String ed = (edificio == null) ? "" : edificio.trim().toLowerCase();
        final int capFiltro = minCap;

        return archivio.getAule().values().stream()
                .filter(a -> a.getCapienza() >= capFiltro)
                .filter(a -> testo.isEmpty()
                        || (a.getCodice() != null && a.getCodice().toLowerCase().contains(testo))
                        || (a.getNome() != null && a.getNome().toLowerCase().contains(testo)))
                .filter(a -> ed.isEmpty()
                        || (a.getEdificio() != null && a.getEdificio().toLowerCase().contains(ed)))
                .filter(a -> piano == null || a.getPiano() == piano)
                .sorted(Comparator.comparing(Aula::getCodice, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    private void validaAula(Aula aula) throws ValidazioneException {
        if (aula == null) throw new ValidazioneException("Aula nulla");
        if (aula.getCodice() == null || aula.getCodice().trim().isEmpty()) {
            throw new ValidazioneException("Il codice dell'aula e obbligatorio");
        }
        validaCampiModifica(aula.getNome(), aula.getEdificio(), aula.getCapienza());
    }

    private void validaCampiModifica(String nome, String edificio, int capienza) throws ValidazioneException {
        if (nome == null || nome.trim().isEmpty()) throw new ValidazioneException("Il nome dell'aula e obbligatorio");
        if (edificio == null || edificio.trim().isEmpty()) throw new ValidazioneException("L'edificio e obbligatorio");
        if (capienza <= 0) throw new ValidazioneException("La capienza deve essere maggiore di zero");
    }
}
