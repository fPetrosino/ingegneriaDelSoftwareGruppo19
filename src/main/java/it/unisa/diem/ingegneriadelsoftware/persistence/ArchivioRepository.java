package it.unisa.diem.ingegneriadelsoftware.persistence;

import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;

/**
 * @brief Interfaccia per salvare e caricare l'archivio.
 *
 * Grazie a questa interfaccia i gestori non dipendono da come vengono salvati i dati
 * (file di testo, database, ...): basta passare un'implementazione diversa.
 */
public interface ArchivioRepository {
    /**
     * @brief Salva tutto il contenuto dell'archivio.
     * @param archivio archivio da salvare
     * @throws PersistenzaException se il salvataggio non va a buon fine
     */
    void salva(Archivio archivio) throws PersistenzaException;

    /**
     * @brief Carica l'archivio salvato in precedenza.
     * @return archivio con aule, docenti e prenotazioni
     * @throws PersistenzaException se i dati non possono essere letti o non sono nel formato corretto
     */
    Archivio carica() throws PersistenzaException;
}

