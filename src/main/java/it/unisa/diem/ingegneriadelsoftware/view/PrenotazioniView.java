package it.unisa.diem.ingegneriadelsoftware.view;

import it.unisa.diem.ingegneriadelsoftware.controller.PrenotazioniController;
import it.unisa.diem.ingegneriadelsoftware.exceptions.DominioException;
import it.unisa.diem.ingegneriadelsoftware.model.Aula;
import it.unisa.diem.ingegneriadelsoftware.model.Docente;
import it.unisa.diem.ingegneriadelsoftware.model.Prenotazione;
import it.unisa.diem.ingegneriadelsoftware.model.TipoAttivita;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @brief Schermata JavaFX per la gestione delle prenotazioni.
 *
 * Mostra le prenotazioni in ordine cronologico con i filtri per aula e docente e permette di
 * crearle (singole o ricorrenti), modificarle, cancellarle e cercare le aule disponibili.
 */
public class PrenotazioniView {
    private final PrenotazioniController controller;
    private final BorderPane root = new BorderPane();
    private final TableView<Prenotazione> table = new TableView<>();
    private final ComboBox<Aula> cbFiltroAula = new ComboBox<>();
    private final ComboBox<Docente> cbFiltroDocente = new ComboBox<>();
    private final DatePicker dpFiltroData = new DatePicker();

    /**
     * @brief Crea la schermata e carica subito le prenotazioni.
     * @param controller controller a cui vengono passate le azioni dell'utente
     */
    public PrenotazioniView(PrenotazioniController controller) {
        this.controller = controller;
        costruisciUI();
        aggiornaDati();
    }

    /**
     * @brief Restituisce il pannello principale della schermata, da inserire nella finestra.
     * @return pannello radice
     */
    public Pane getRoot() {
        return root;
    }

    /**
     * @brief Ricarica i menu dei filtri e la tabella.
     *
     * Va chiamato quando cambiano aule o docenti. I filtri selezionati vengono mantenuti
     * se l'aula o il docente esistono ancora.
     */
    public void aggiornaDati() {
        Aula aulaSelezionata = cbFiltroAula.getValue();
        Docente docenteSelezionato = cbFiltroDocente.getValue();

        cbFiltroAula.getItems().setAll(controller.getTutteAule());
        cbFiltroDocente.getItems().setAll(controller.getTuttiDocenti());

        cbFiltroAula.setValue(controller.getTutteAule().contains(aulaSelezionata) ? aulaSelezionata : null);
        cbFiltroDocente.setValue(controller.getTuttiDocenti().contains(docenteSelezionato) ? docenteSelezionato : null);

        aggiornaTabella();
    }

    /**
     * @brief Restituisce il numero totale di prenotazioni (usato nella dashboard).
     * @return numero di prenotazioni
     */
    public int getNumeroPrenotazioni() {
        return controller.getPrenotazioniFiltrate(null, null, null).size();
    }

    private void aggiornaTabella() {
        table.setItems(FXCollections.observableArrayList(
                controller.getPrenotazioniFiltrate(cbFiltroAula.getValue(), cbFiltroDocente.getValue(),
                        dpFiltroData.getValue())));
        table.refresh();
    }

    private void costruisciUI() {
        root.setPadding(new Insets(10));

        cbFiltroAula.setPromptText("Tutte le aule");
        cbFiltroDocente.setPromptText("Tutti i docenti");
        dpFiltroData.setPromptText("Tutte le date");
        dpFiltroData.setPrefWidth(130);

        Button btnFiltra = new Button("Applica filtri");
        Button btnPulisciFiltri = new Button("Reset filtri");
        Button btnDisponibilita = new Button("Cerca aule disponibili");
        btnFiltra.setOnAction(e -> aggiornaTabella());
        btnPulisciFiltri.setOnAction(e -> {
            cbFiltroAula.setValue(null);
            cbFiltroDocente.setValue(null);
            dpFiltroData.setValue(null);
            aggiornaTabella();
        });
        btnDisponibilita.setOnAction(e -> apriDialogDisponibilita());

        Button btnNuova = new Button("+ Aggiungi prenotazione");
        btnNuova.setOnAction(e -> apriDialogNuovaPrenotazione());
        Label titolo = new Label("Prenotazioni");
        titolo.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");
        Region spazioTitolo = new Region();
        HBox.setHgrow(spazioTitolo, Priority.ALWAYS);
        HBox intestazione = new HBox(10, titolo, spazioTitolo, btnNuova);
        intestazione.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        HBox rigaFiltri = new HBox(10,
                new Label("Aula:"), cbFiltroAula,
                new Label("Docente:"), cbFiltroDocente,
                new Label("Data:"), dpFiltroData,
                btnFiltra, btnPulisciFiltri, btnDisponibilita);
        rigaFiltri.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
        rigaFiltri.setPadding(new Insets(12, 0, 12, 0));

        VBox barraSuperiore = new VBox(4, intestazione, rigaFiltri);
        barraSuperiore.setPadding(new Insets(0, 0, 8, 0));
        root.setTop(barraSuperiore);

        TableColumn<Prenotazione, String> colData = new TableColumn<>("Data");
        colData.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getData().toString()));

        TableColumn<Prenotazione, String> colOrario = new TableColumn<>("Orario");
        colOrario.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getOraInizio() + " - " + c.getValue().getOraFine()));

        TableColumn<Prenotazione, String> colAula = new TableColumn<>("Aula");
        colAula.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAula().getCodice()));

        TableColumn<Prenotazione, String> colDocente = new TableColumn<>("Docente");
        colDocente.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getDocente().getCognome() + " " + c.getValue().getDocente().getNome()));

        TableColumn<Prenotazione, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoAttivita().name()));

        TableColumn<Prenotazione, String> colDenom = new TableColumn<>("Attivita");
        colDenom.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDenominazione()));

        TableColumn<Prenotazione, String> colRic = new TableColumn<>("Ricorrente");
        colRic.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().isRicorrente() ? "Si" : "No"));

        table.getColumns().addAll(colData, colOrario, colAula, colDocente, colTipo, colDenom, colRic);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        root.setCenter(table);

        Button btnModifica = new Button("Modifica prenotazione");
        btnModifica.setOnAction(e -> apriDialogModificaPrenotazione());
        Button btnElimina = new Button("Elimina prenotazione");
        btnElimina.setOnAction(e -> eliminaPrenotazione());
        Region spazioBottom = new Region();
        HBox.setHgrow(spazioBottom, Priority.ALWAYS);
        HBox bottomBar = new HBox(10, btnModifica, spazioBottom, btnElimina);
        bottomBar.setPadding(new Insets(12, 0, 0, 0));
        bottomBar.setAlignment(javafx.geometry.Pos.CENTER_RIGHT);
        root.setBottom(bottomBar);
    }

    private void eliminaPrenotazione() {
        Prenotazione selezionata = table.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraErrore("Selezionare una prenotazione da eliminare.");
            return;
        }

        ButtonType btnElimina = new ButtonType("Elimina", ButtonBar.ButtonData.OK_DONE);
        ButtonType btnAnnulla = new ButtonType("Annulla", ButtonBar.ButtonData.CANCEL_CLOSE);
        Alert conferma = new Alert(Alert.AlertType.CONFIRMATION);
        conferma.setTitle("Conferma eliminazione");
        conferma.setHeaderText("Eliminare la prenotazione selezionata?");

        String dettagli = "Data: " + selezionata.getData() + "\n"
                + "Orario: " + selezionata.getOraInizio() + " - " + selezionata.getOraFine() + "\n"
                + "Aula: " + selezionata.getAula().getCodice() + "\n"
                + "Docente: " + selezionata.getDocente().getCognome() + " "
                + selezionata.getDocente().getNome();
        Label lblDettagli = new Label(dettagli);
        lblDettagli.setStyle("-fx-line-spacing: 4px;");
        VBox contenuto = new VBox(12, lblDettagli);
        contenuto.setPadding(new Insets(8, 4, 4, 4));

        CheckBox chkTuttaSerie = new CheckBox("Elimina anche questa e tutte le occorrenze successive della serie ricorrente");
        chkTuttaSerie.setWrapText(true);
        if (selezionata.isRicorrente()) {
            contenuto.getChildren().add(chkTuttaSerie);
        }
        conferma.getDialogPane().setContent(contenuto);
        conferma.getDialogPane().getButtonTypes().clear();
        conferma.getDialogPane().getButtonTypes().addAll(btnElimina, btnAnnulla);

        if (!conferma.showAndWait().filter(b -> b == btnElimina).isPresent()) {
            return;
        }
        try {
            if (selezionata.isRicorrente() && chkTuttaSerie.isSelected()) {
                int rimosse = controller.cancellaSerieFutura(selezionata);
                aggiornaTabella();
                mostraInfo("Occorrenze eliminate da " + selezionata.getData() + " in poi: " + rimosse
                        + ". Le prenotazioni precedenti sono state mantenute.");
            } else {
                controller.cancellaSingola(selezionata);
                aggiornaTabella();
            }
        } catch (DominioException ex) {
            mostraErrore(ex.getMessage());
        }
    }

    private void apriDialogModificaPrenotazione() {
        Prenotazione selezionata = table.getSelectionModel().getSelectedItem();
        if (selezionata == null) {
            mostraErrore("Selezionare una prenotazione da modificare.");
            return;
        }
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Modifica prenotazione");
        ComboBox<Aula> cbAula = new ComboBox<>(FXCollections.observableArrayList(controller.getTutteAule()));
        cbAula.setValue(selezionata.getAula());
        ComboBox<Docente> cbDocente = new ComboBox<>(FXCollections.observableArrayList(controller.getTuttiDocenti()));
        cbDocente.setValue(selezionata.getDocente());
        ComboBox<TipoAttivita> cbTipo = new ComboBox<>(FXCollections.observableArrayList(TipoAttivita.values()));
        cbTipo.setValue(selezionata.getTipoAttivita());
        TextField fDenom = new TextField(selezionata.getDenominazione());
        DatePicker dpData = new DatePicker(selezionata.getData());
        TextField fInizio = new TextField(selezionata.getOraInizio().toString());
        TextField fFine = new TextField(selezionata.getOraFine().toString());
        GridPane grid = new GridPane();
        grid.setHgap(8); grid.setVgap(8); grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("Aula:"), cbAula);
        grid.addRow(1, new Label("Docente:"), cbDocente);
        grid.addRow(2, new Label("Tipo attività:"), cbTipo);
        grid.addRow(3, new Label("Denominazione:"), fDenom);
        grid.addRow(4, new Label("Data:"), dpData);
        grid.addRow(5, new Label("Ora inizio:"), fInizio);
        grid.addRow(6, new Label("Ora fine:"), fFine);
        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        if (dialog.showAndWait().filter(b -> b == ButtonType.OK).isPresent()) {
            try {
                controller.modificaPrenotazione(selezionata, cbAula.getValue(), cbDocente.getValue(),
                        cbTipo.getValue(), fDenom.getText(), dpData.getValue(), fInizio.getText(), fFine.getText());
                aggiornaTabella();
            } catch (DominioException ex) {
                mostraErrore(ex.getMessage());
            }
        }
    }

    private void apriDialogDisponibilita() {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Verifica Disponibilita Aule");

        DatePicker dpData = new DatePicker(LocalDate.now());
        TextField fInizio = new TextField("09:00");
        TextField fFine = new TextField("11:00");

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("Data:"), dpData);
        grid.addRow(1, new Label("Ora inizio:"), fInizio);
        grid.addRow(2, new Label("Ora fine:"), fFine);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        if (dialog.showAndWait().filter(b -> b == ButtonType.OK).isPresent()) {
            try {
                List<Aula> libere = controller.cercaAuleDisponibili(
                        dpData.getValue(), fInizio.getText(), fFine.getText());
                String testo = libere.isEmpty()
                        ? "Nessuna aula disponibile nella fascia indicata."
                        : libere.stream().map(Aula::toString).collect(Collectors.joining("\n"));
                mostraInfo(testo);
            } catch (DominioException ex) {
                mostraErrore(ex.getMessage());
            }
        }
    }

    private void apriDialogNuovaPrenotazione() {
        List<Aula> aule = controller.getTutteAule();
        List<Docente> docenti = controller.getTuttiDocenti();
        if (aule.isEmpty() || docenti.isEmpty()) {
            mostraErrore("Inserire almeno un'aula e un docente prima di creare una prenotazione.");
            return;
        }

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Nuova Prenotazione");

        ComboBox<Aula> cbAula = new ComboBox<>(FXCollections.observableArrayList(aule));
        cbAula.getSelectionModel().selectFirst();

        ComboBox<Docente> cbDocente = new ComboBox<>(FXCollections.observableArrayList(docenti));
        cbDocente.getSelectionModel().selectFirst();

        ComboBox<TipoAttivita> cbTipo = new ComboBox<>(FXCollections.observableArrayList(TipoAttivita.values()));
        cbTipo.getSelectionModel().selectFirst();

        TextField fDenom = new TextField();
        fDenom.setPromptText("Es. Ingegneria del Software");

        DatePicker dpData = new DatePicker(LocalDate.now());
        TextField fInizio = new TextField("09:00");
        TextField fFine = new TextField("11:00");

        CheckBox chkRicorrente = new CheckBox("Ricorrenza settimanale fino a:");
        DatePicker dpFineRic = new DatePicker(LocalDate.now().plusWeeks(4));
        dpFineRic.setDisable(true);
        chkRicorrente.setOnAction(e -> dpFineRic.setDisable(!chkRicorrente.isSelected()));

        GridPane grid = new GridPane();
        grid.setHgap(8);
        grid.setVgap(8);
        grid.setPadding(new Insets(10));
        grid.addRow(0, new Label("Aula:"), cbAula);
        grid.addRow(1, new Label("Docente:"), cbDocente);
        grid.addRow(2, new Label("Tipo attivita:"), cbTipo);
        grid.addRow(3, new Label("Denominazione:"), fDenom);
        grid.addRow(4, new Label("Data:"), dpData);
        grid.addRow(5, new Label("Ora inizio:"), fInizio);
        grid.addRow(6, new Label("Ora fine:"), fFine);
        grid.addRow(7, chkRicorrente, dpFineRic);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        Optional<ButtonType> res = dialog.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                controller.salvaPrenotazione(
                        cbAula.getValue(),
                        cbDocente.getValue(),
                        cbTipo.getValue(),
                        fDenom.getText(),
                        dpData.getValue(),
                        fInizio.getText(),
                        fFine.getText(),
                        chkRicorrente.isSelected(),
                        dpFineRic.getValue()
                );
                aggiornaTabella();
            } catch (DominioException ex) {
                mostraErrore(ex.getMessage());
            }
        }
    }

    private void mostraErrore(String msg) {
        new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK).showAndWait();
    }

    private void mostraInfo(String msg) {
        new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK).showAndWait();
    }
}
