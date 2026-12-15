package it.unisa.diem.ingegneriadelsoftware.exceptions;

/**
 * @brief Eccezione lanciata quando il salvataggio o il caricamento dei file non va a buon fine.
 */
public class PersistenzaException extends DominioException {
    /**
     * @brief Crea l'eccezione con un messaggio e l'errore di I/O originale.
     * @param message messaggio da mostrare all'utente
     * @param cause eccezione che ha causato il problema (ad esempio una IOException)
     */
    public PersistenzaException(String message, Throwable cause) {
        super(message, cause);
    }
}
