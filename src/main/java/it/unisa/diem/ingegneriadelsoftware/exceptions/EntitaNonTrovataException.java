package it.unisa.diem.ingegneriadelsoftware.exceptions;

/**
 * @brief Eccezione lanciata quando si cerca un'aula, un docente o una prenotazione che non esiste.
 */
public class EntitaNonTrovataException extends DominioException {
    /**
     * @brief Crea l'eccezione con un messaggio.
     * @param message messaggio che indica quale elemento non è stato trovato
     */
    public EntitaNonTrovataException(String message) {
        super(message);
    }
}
