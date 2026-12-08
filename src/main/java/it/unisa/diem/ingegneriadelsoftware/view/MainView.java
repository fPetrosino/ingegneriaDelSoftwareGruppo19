package it.unisa.diem.ingegneriadelsoftware.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

/**
 * @brief Finestra principale con il menu laterale (Dashboard, Prenotazioni, Aule, Docenti).
 *
 * Cliccando su una voce del menu viene mostrata al centro la schermata corrispondente.
 */
public class MainView {
    private final BorderPane root = new BorderPane();
    private final BorderPane contenuto = new BorderPane();
    private final Label navDashboard = creaVoce("Dashboard", true);
    private final Label navPrenotazioni = creaVoce("Prenotazioni", false);
    private final Label navAule = creaVoce("Aule", false);
    private final Label navDocenti = creaVoce("Docenti", false);

    /**
     * @brief Costruisce il menu laterale e mostra la dashboard all'avvio.
     * @param prenotazioniView schermata delle prenotazioni
     * @param auleView schermata delle aule
     * @param docentiView schermata dei docenti
     */
    public MainView(PrenotazioniView prenotazioniView, AuleView auleView, DocentiView docentiView) {
    }

    private void mostraDashboard(AuleView aule, DocentiView docenti, PrenotazioniView prenotazioni) {
    }

    private VBox creaRiepilogo(String titolo, String valore) {
    }

    private Label creaVoce(String testo, boolean selezionata) {
    }

    private void seleziona(Label voce) {
    }

    /**
     * @brief Restituisce il pannello principale da usare come radice della scena.
     * @return pannello radice
     */
    public Parent getRoot() { 
        return root; }
} 

