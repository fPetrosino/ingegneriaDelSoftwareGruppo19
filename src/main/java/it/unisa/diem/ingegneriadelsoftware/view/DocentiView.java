package it.unisa.diem.ingegneriadelsoftware.view;

import it.unisa.diem.ingegneriadelsoftware.controller.DocentiController;
import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Optional;
import java.util.Collections;
import java.util.Comparator;

/**
 * @brief Schermata JavaFX per la gestione dei docenti.
 *
 * Mostra la tabella dei docenti ordinati per cognome e nome e permette di cercarli,
 * aggiungerli, modificarli ed eliminarli.
 */
public class DocentiView {
    private final DocentiController controller;
    private final BorderPane root = new BorderPane();
    private final TableView<Docente> table = new TableView<>();
    private final TextField txtCerca = new TextField();

    /**
     * @brief Crea la schermata e carica subito l'elenco dei docenti.
     * @param controller controller a cui vengono passate le azioni dell'utente
     */
    public DocentiView(DocentiController controller) {
        this.controller = controller;
        costruisciUI();
        aggiornaTabella();
    }

    /**
     * @brief Restituisce il pannello principale della schermata, da inserire nella finestra.
     * @return pannello radice
     */
    public Pane getRoot() {
        return root;
    }

    /**
     * @brief Ricarica la tabella con tutti i docenti, ordinati per cognome e nome.
     */
    public void aggiornaTabella() {
    }

    /**
     * @brief Restituisce quanti docenti sono registrati (usato nella dashboard).
     * @return numero di docenti
     */
    public int getNumeroDocenti() { return controller.getDocentiOrdinati().size(); }

    private void costruisciUI() {
    }

    private void eliminaSelezionato() {
    }

    private void apriDialogDocente(Docente esistente) {
    }

    private void mostraErrore(String msg) {
    }
}
