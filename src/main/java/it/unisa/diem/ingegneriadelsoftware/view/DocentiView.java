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
        java.util.List<Docente> docenti = new java.util.ArrayList<>(controller.getDocentiOrdinati());
        Collections.sort(docenti, new Comparator<Docente>() {
            @Override public int compare(Docente a, Docente b) {
                int confronto = a.getCognome().compareToIgnoreCase(b.getCognome());
                return confronto != 0 ? confronto : a.getNome().compareToIgnoreCase(b.getNome());
            }
        });
        table.setItems(FXCollections.observableArrayList(docenti));
    }

    /**
     * @brief Restituisce quanti docenti sono registrati (usato nella dashboard).
     * @return numero di docenti
     */
    public int getNumeroDocenti() { return controller.getDocentiOrdinati().size(); }

    private void costruisciUI() {
        root.setPadding(new Insets(10));

        txtCerca.setPromptText("Cerca per cognome o e-mail...");
        Button btnCerca = new Button("Cerca");
        Button btnReset = new Button("Mostra tutti");

        btnCerca.setOnAction(e -> {
            java.util.List<Docente> risultati = new java.util.ArrayList<>(controller.cercaDocenti(txtCerca.getText()));
            Collections.sort(risultati, new Comparator<Docente>() {
                @Override public int compare(Docente a, Docente b) {
                    int confronto = a.getCognome().compareToIgnoreCase(b.getCognome());
                    return confronto != 0 ? confronto : a.getNome().compareToIgnoreCase(b.getNome());
                }
            });
            table.setItems(FXCollections.observableArrayList(risultati));
        });
        btnReset.setOnAction(e -> {
            txtCerca.clear();
            aggiornaTabella();
        });

        Button btnNuovo = new Button("+ Aggiungi docente");
        btnNuovo.setOnAction(e -> apriDialogDocente(null));
        Region spazioTop = new Region();
        HBox.setHgrow(spazioTop, Priority.ALWAYS);
        HBox topBar = new HBox(8, new Label("Ricerca:"), txtCerca, btnCerca, btnReset, spazioTop, btnNuovo);
        topBar.setPadding(new Insets(0, 0, 10, 0));
        root.setTop(topBar);

        TableColumn<Docente, String> colCognome = new TableColumn<>("Cognome");
        colCognome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCognome()));

        TableColumn<Docente, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNome()));

        TableColumn<Docente, String> colEmail = new TableColumn<>("E-mail Istituzionale");
        colEmail.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEmail()));

        table.getColumns().addAll(colCognome, colNome, colEmail);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        root.setCenter(table);

        Button btnModifica = new Button("Modifica");
        Button btnElimina = new Button("Elimina");

        btnModifica.setOnAction(e -> {
            Docente sel = table.getSelectionModel().getSelectedItem();
            if (sel != null) apriDialogDocente(sel);
        });
        btnElimina.setOnAction(e -> eliminaSelezionato());

        Region spazioBottom = new Region();
        HBox.setHgrow(spazioBottom, Priority.ALWAYS);
        HBox bottomBar = new HBox(10, btnModifica, spazioBottom, btnElimina);
        bottomBar.setPadding(new Insets(10, 0, 0, 0));
        root.setBottom(bottomBar);
    }

    private void eliminaSelezionato() {
        Docente sel = table.getSelectionModel().getSelectedItem();
        if (sel == null) {
            mostraErrore("Selezionare un docente da eliminare.");
            return;
        }
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                "Eliminare il docente selezionato e tutte le sue prenotazioni?", ButtonType.OK, ButtonType.CANCEL);
        conferma.setHeaderText("Conferma eliminazione");
        Optional<ButtonType> scelta = conferma.showAndWait();
        if (!scelta.isPresent() || scelta.get() != ButtonType.OK) return;
        try {
            controller.eliminaDocente(sel.getEmail());
            aggiornaTabella();
        } catch (DominioException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    private void apriDialogDocente(Docente esistente) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(esistente == null ? "Nuovo Docente" : "Modifica Docente");

        TextField fEmail = new TextField(esistente != null ? esistente.getEmail() : "");
        fEmail.setDisable(esistente != null);
        TextField fNome = new TextField(esistente != null ? esistente.getNome() : "");
        TextField fCognome = new TextField(esistente != null ? esistente.getCognome() : "");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("E-mail:"), fEmail);
        grid.addRow(1, new Label("Nome:"), fNome);
        grid.addRow(2, new Label("Cognome:"), fCognome);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> res = dialog.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            if (esistente != null) {
                Alert conferma = new Alert(Alert.AlertType.CONFIRMATION,
                        "Confermi di voler salvare le modifiche apportate al docente?", ButtonType.OK, ButtonType.CANCEL);
                conferma.setHeaderText("Conferma modifica");
                Optional<ButtonType> scelta = conferma.showAndWait();
                if (!scelta.isPresent() || scelta.get() != ButtonType.OK) return;
            }
            try {
                if (esistente == null) {
                    controller.inserisciDocente(fEmail.getText(), fNome.getText(), fCognome.getText());
                } else {
                    controller.modificaDocente(esistente.getEmail(), fNome.getText(), fCognome.getText());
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
