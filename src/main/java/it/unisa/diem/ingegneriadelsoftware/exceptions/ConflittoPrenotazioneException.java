package it.unisa.diem.ingegneriadelsoftware.exceptions;

/**
 * @brief Eccezione lanciata quando una prenotazione si sovrappone a un'altra.
 *
 * Succede se l'aula è già occupata in quella fascia oraria
 * oppure se il docente è già impegnato in un'altra aula.
 */
public class ConflittoPrenotazioneException extends DominioException {
    /**
     * @brief Crea l'eccezione con un messaggio che descrive il conflitto.
     * @param message messaggio da mostrare all'utente
     */
    public ConflittoPrenotazioneException(String message) {
        super(message);
    }
}
