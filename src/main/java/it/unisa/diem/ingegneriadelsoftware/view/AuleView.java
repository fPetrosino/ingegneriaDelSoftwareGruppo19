package it.unisa.diem.ingegneriadelsoftware.view;

import it.unisa.diem.ingegneriadelsoftware.controller.AuleController;
import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Optional;
import java.util.Collections;
import java.util.Comparator;

/**
 * @brief Schermata JavaFX per la gestione delle aule.
 *
 * Mostra la tabella delle aule ordinate per nome e permette di cercarle,
 * aggiungerle, modificarle ed eliminarle.
 */
public class AuleView {
    private final AuleController controller;
    private final BorderPane root = new BorderPane();
    private final TableView<Aula> table = new TableView<>();
    private final TextField txtCerca = new TextField();
    private final TextField txtEdificio = new TextField();
    private final TextField txtPiano = new TextField();
    private final TextField txtCapMin = new TextField();

    /**
     * @brief Crea la schermata e carica subito l'elenco delle aule.
     * @param controller controller a cui vengono passate le azioni dell'utente
     */
    public AuleView(AuleController controller) {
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
     * @brief Ricarica la tabella con tutte le aule, ordinate per nome e poi per codice.
     */
    public void aggiornaTabella() {
    }

    /**
     * @brief Restituisce quante aule sono registrate (usato nella dashboard).
     * @return numero di aule
     */
    public int getNumeroAule() { 
        return controller.getTutteAule().size(); 
    }

    private void costruisciUI() {
    }

    private void cerca() {
    }

    private void eliminaSelezionata() {
    }

    private void apriDialogAula(Aula esistente) {
    }

    private void mostraErrore(String msg) {
    }
}
 
