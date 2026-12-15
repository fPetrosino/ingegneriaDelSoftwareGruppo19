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
        root.getStyleClass().add("app-root");

        VBox sidebar = new VBox(12);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setPadding(new Insets(25, 16, 20, 16));
        sidebar.setPrefWidth(215);
        sidebar.setMinWidth(195);

        Label logo = new Label("Università");
        logo.getStyleClass().add("app-title");
        Label sottotitolo = new Label("GESTIONE AULE UNIVERSITARIE");
        sottotitolo.getStyleClass().add("app-subtitle");
        VBox intestazione = new VBox(5, logo, sottotitolo);
        intestazione.setPadding(new Insets(0, 4, 22, 4));

        Label menu = new Label("MENU PRINCIPALE");
        menu.getStyleClass().add("sidebar-caption");
        VBox navigazione = new VBox(7, navDashboard, navPrenotazioni, navAule, navDocenti);
        sidebar.getChildren().addAll(intestazione, menu, navigazione);
        VBox.setVgrow(navigazione, Priority.NEVER);

        contenuto.getStyleClass().add("content-area");
        mostraDashboard(auleView, docentiView, prenotazioniView);

        navDashboard.setOnMouseClicked(e -> {
            seleziona(navDashboard);
            mostraDashboard(auleView, docentiView, prenotazioniView);
        });
        navPrenotazioni.setOnMouseClicked(e -> {
            seleziona(navPrenotazioni);
            prenotazioniView.aggiornaDati();
            contenuto.setCenter(prenotazioniView.getRoot());
        });
        navAule.setOnMouseClicked(e -> {
            seleziona(navAule);
            auleView.aggiornaTabella();
            contenuto.setCenter(auleView.getRoot());
        });
        navDocenti.setOnMouseClicked(e -> {
            seleziona(navDocenti);
            docentiView.aggiornaTabella();
            contenuto.setCenter(docentiView.getRoot());
        });

        root.setLeft(sidebar);
        root.setCenter(contenuto);
    }

    private void mostraDashboard(AuleView aule, DocentiView docenti, PrenotazioniView prenotazioni) {
        VBox dashboard = new VBox(18);
        dashboard.setPadding(new Insets(28));
        Label titolo = new Label("Dashboard");
        titolo.getStyleClass().add("page-title");
        Label descrizione = new Label("Panoramica del sistema di gestione delle aule universitarie");
        descrizione.getStyleClass().add("page-subtitle");

        HBox riepiloghi = new HBox(14,
                creaRiepilogo("Aule registrate", String.valueOf(aule.getNumeroAule())),
                creaRiepilogo("Docenti registrati", String.valueOf(docenti.getNumeroDocenti())),
                creaRiepilogo("Prenotazioni", String.valueOf(prenotazioni.getNumeroPrenotazioni())));
        VBox pannello = new VBox(8,
                new Label("Benvenuto nel sistema Università"),
                new Label("Utilizza il menu laterale per gestire prenotazioni, aule e docenti."));
        pannello.getStyleClass().add("dashboard-panel");
        pannello.getChildren().get(0).getStyleClass().add("panel-title");
        pannello.getChildren().get(1).getStyleClass().add("page-subtitle");
        dashboard.getChildren().addAll(titolo, descrizione, riepiloghi, pannello);
        contenuto.setCenter(dashboard);
    }

    private VBox creaRiepilogo(String titolo, String valore) {
        Label nome = new Label(titolo);
        nome.getStyleClass().add("stat-label");
        Label numero = new Label(valore);
        numero.getStyleClass().add("stat-value");
        VBox box = new VBox(9, nome, numero);
        box.getStyleClass().add("stat-card");
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(18));
        HBox.setHgrow(box, Priority.ALWAYS);
        box.setMaxWidth(Double.MAX_VALUE);
        return box;
    }

    private Label creaVoce(String testo, boolean selezionata) {
        Label voce = new Label(testo);
        voce.getStyleClass().add("sidebar-item");
        if (selezionata) voce.getStyleClass().add("sidebar-item-selected");
        voce.setMaxWidth(Double.MAX_VALUE);
        voce.setPadding(new Insets(11, 13, 11, 13));
        return voce;
    }

    private void seleziona(Label voce) {
        navDashboard.getStyleClass().remove("sidebar-item-selected");
        navPrenotazioni.getStyleClass().remove("sidebar-item-selected");
        navAule.getStyleClass().remove("sidebar-item-selected");
        navDocenti.getStyleClass().remove("sidebar-item-selected");
        voce.getStyleClass().add("sidebar-item-selected");
    }

    /**
     * @brief Restituisce il pannello principale da usare come radice della scena.
     * @return pannello radice
     */
    public Parent getRoot() { return root; }
}

