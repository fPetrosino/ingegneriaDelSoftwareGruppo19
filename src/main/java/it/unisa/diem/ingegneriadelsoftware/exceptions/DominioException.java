package it.unisa.diem.ingegneriadelsoftware.exceptions;

/**
 * @brief Eccezione base dell'applicazione.
 *
 * Tutte le altre eccezioni del progetto la estendono, così i controller e le viste
 * possono gestire gli errori con un unico catch.
 */
public class DominioException extends Exception {
    /**
     * @brief Crea l'eccezione con un messaggio.
     * @param message messaggio da mostrare all'utente
     */
    public DominioException(String message) {
        super(message);
    }

    /**
     * @brief Crea l'eccezione con un messaggio e l'eccezione che l'ha causata.
     * @param message messaggio da mostrare all'utente
     * @param cause eccezione originale
     */
    public DominioException(String message, Throwable cause) {
        super(message, cause);
    }
}
