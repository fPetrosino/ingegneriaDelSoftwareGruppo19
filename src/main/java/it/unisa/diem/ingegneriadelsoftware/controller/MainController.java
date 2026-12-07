package it.unisa.diem.ingegneriadelsoftware.controller;

/**
 * @brief Raccoglie in un unico oggetto i tre controller dell'applicazione.
 */
public class MainController {
    private final AuleController auleController;
    private final DocentiController docentiController;
    private final PrenotazioniController prenotazioniController;

    /**
     * @brief Crea il controller principale a partire dai tre controller specifici.
     * @param auleController controller delle aule
     * @param docentiController controller dei docenti
     * @param prenotazioniController controller delle prenotazioni
     */
    public MainController(AuleController auleController, DocentiController docentiController, PrenotazioniController prenotazioniController) {
        this.auleController = auleController;
        this.docentiController = docentiController;
        this.prenotazioniController = prenotazioniController;
    }

    /**
     * @brief Restituisce il controller delle aule.
     * @return controller delle aule
     */
    public AuleController getAuleController() { 
        return auleController; 
    }
    
    /**
     * @brief Restituisce il controller dei docenti.
     * @return controller dei docenti
     */
    public DocentiController getDocentiController() {
        return docentiController;
    }
    /**
     * @brief Restituisce il controller delle prenotazioni.
     * @return controller delle prenotazioni
     */
    public PrenotazioniController getPrenotazioniController() { 
        return prenotazioniController; 
    }
}
