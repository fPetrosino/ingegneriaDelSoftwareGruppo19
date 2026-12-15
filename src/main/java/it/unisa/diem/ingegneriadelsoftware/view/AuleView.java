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
        java.util.List<Aula> aule = new java.util.ArrayList<>(controller.getTutteAule());
        Collections.sort(aule, new Comparator<Aula>() {
            @Override public int compare(Aula a, Aula b) {
                int confronto = a.getNome().compareToIgnoreCase(b.getNome());
                return confronto != 0 ? confronto : a.getCodice().compareToIgnoreCase(b.getCodice());
            }
        });
        table.setItems(FXCollections.observableArrayList(aule));
    }

    /**
     * @brief Restituisce quante aule sono registrate (usato nella dashboard).
     * @return numero di aule
     */
    public int getNumeroAule() { return controller.getTutteAule().size(); }

    private void costruisciUI() {
        root.setPadding(new Insets(10));

        txtCerca.setPromptText("Codice o nome...");
        txtEdificio.setPromptText("Edificio");
        txtEdificio.setPrefWidth(110);
        txtPiano.setPromptText("Piano");
        txtPiano.setPrefWidth(60);
        txtCapMin.setPromptText("Cap. min");
        txtCapMin.setPrefWidth(80);

        Button btnCerca = new Button("Cerca");
        Button btnReset = new Button("Mostra tutte");
        btnCerca.setOnAction(e -> cerca());
        btnReset.setOnAction(e -> {
            txtCerca.clear();
            txtEdificio.clear();
            txtPiano.clear();
            txtCapMin.clear();
            aggiornaTabella();
        });

        Button btnNuova = new Button("+ Aggiungi aula");
        btnNuova.setOnAction(e -> apriDialogAula(null));
        Region spazioTop = new Region();
        HBox.setHgrow(spazioTop, Priority.ALWAYS);
        HBox topBar = new HBox(8, new Label("Filtro:"), txtCerca, txtEdificio, txtPiano,
                new Label("Capienza min:"), txtCapMin, btnCerca, btnReset, spazioTop, btnNuova);
        topBar.setPadding(new Insets(0, 0, 10, 0));
        root.setTop(topBar);

        TableColumn<Aula, String> colCodice = new TableColumn<>("Codice");
        colCodice.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodice()));

        TableColumn<Aula, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));

        TableColumn<Aula, String> colEdificio = new TableColumn<>("Edificio");
        colEdificio.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEdificio()));

        TableColumn<Aula, Integer> colPiano = new TableColumn<>("Piano");
        colPiano.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getPiano()).asObject());

        TableColumn<Aula, Integer> colCap = new TableColumn<>("Capienza");
        colCap.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCapienza()).asObject());

        table.getColumns().addAll(colCodice, colNome, colEdificio, colPiano, colCap);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        root.setCenter(table);

        Button btnModifica = new Button("Modifica");
        Button btnElimina = new Button("Elimina");

        btnModifica.setOnAction(e -> {
            Aula sel = table.getSelectionModel().getSelectedItem();
            if (sel != null) apriDialogAula(sel);
        });
        btnElimina.setOnAction(e -> eliminaSelezionata());

        Region spazioBottom = new Region();
        HBox.setHgrow(spazioBottom, Priority.ALWAYS);
        HBox bottomBar = new HBox(10, btnModifica, spazioBottom, btnElimina);
        bottomBar.setPadding(new Insets(10, 0, 0, 0));
        root.setBottom(bottomBar);
    }

    private void cerca() {
        try {
            java.util.List<Aula> risultati = new java.util.ArrayList<>(
                    controller.cercaAule(txtCerca.getText(), txtEdificio.getText(),
                            txtPiano.getText(), txtCapMin.getText()));
            Collections.sort(risultati, new Comparator<Aula>() {
                @Override public int compare(Aula a, Aula b) {
                    int confronto = a.getNome().compareToIgnoreCase(b.getNome());
                    return confronto != 0 ? confronto : a.getCodice().compareToIgnoreCase(b.getCodice());
                }
            });
            table.setItems(FXCollections.observableArrayList(risultati));
        } catch (DominioException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    private void eliminaSelezionata() {
        Aula sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostraErrore("Selezionare un'aula da eliminare.");
            return;
        }
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                "Eliminare l’aula selezionata e tutte le prenotazioni associate?", ButtonType.OK, ButtonType.CANCEL);
        conferma.setHeaderText("Conferma eliminazione");
        Optional<ButtonType> scelta = conferma.showAndWait();
        if (!scelta.isPresent() || scelta.get() != ButtonType.OK) return;
        try {
            controller.eliminaAula(sel.getCodice());
            aggiornaTabella();
        } catch (DominioException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    private void apriDialogAula(Aula esistente) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(esistente == null ? "Nuova Aula" : "Modifica Aula");

        TextField fCodice = new TextField(esistente != null ? esistente.getCodice() : "");
        fCodice.setDisable(esistente != null);
        TextField fNome = new TextField(esistente != null ? esistente.getNome() : "");
        TextField fEdificio = new TextField(esistente != null ? esistente.getEdificio() : "");
        TextField fPiano = new TextField(esistente != null ? String.valueOf(esistente.getPiano()) : "0");
        TextField fCapienza = new TextField(esistente != null ? String.valueOf(esistente.getCapienza()) : "50");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("Codice:"), fCodice);
        grid.addRow(1, new Label("Nome:"), fNome);
        grid.addRow(2, new Label("Edificio:"), fEdificio);
        grid.addRow(3, new Label("Piano:"), fPiano);
        grid.addRow(4, new Label("Capienza:"), fCapienza);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> res = dialog.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            if (esistente != null) {
                Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                        "Confermi di voler salvare le modifiche apportate all'aula?", ButtonType.OK, ButtonType.CANCEL);
                conferma.setHeaderText("Conferma modifica");
                Optional<ButtonType> scelta = conferma.showAndWait();
                if (!scelta.isPresent() || scelta.get() != ButtonType.OK) return;
            }
            try {
                if (esistente == null) {
                    controller.inserisciAula(fCodice.getText(), fNome.getText(), fEdificio.getText(),
                            fPiano.getText(), fCapienza.getText());
                } else {
                    controller.modificaAula(esistente.getCodice(), fNome.getText(), fEdificio.getText(),
                            fPiano.getText(), fCapienza.getText());
                }
                aggiornaTabella();
                table.refresh();
            } catch (DominioException ex) {
                mostraErrore(ex.getMessage());
            }
        }
    }

    private void mostraErrore(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        alert.showAndWait();
    }
}

