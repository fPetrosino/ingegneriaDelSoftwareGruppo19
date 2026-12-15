package it.unisa.diem.ingegneriadelsoftware.exceptions;

/**
 * @brief Eccezione lanciata quando i dati inseriti non rispettano i vincoli richiesti.
 *
 * Esempi: campi obbligatori vuoti, capienza non positiva, ora di fine prima dell'ora di inizio.
 */
public class ValidazioneException extends DominioException {
    /**
     * @brief Crea l'eccezione con un messaggio.
     * @param message messaggio che spiega quale dato non è valido
     */
    public ValidazioneException(String message) {
        super(message);
    }
}
