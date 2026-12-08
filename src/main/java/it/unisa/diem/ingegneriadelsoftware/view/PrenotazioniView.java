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
    }

    /**
     * @brief Restituisce il numero totale di prenotazioni (usato nella dashboard).
     * @return numero di prenotazioni
     */
    public int getNumeroPrenotazioni() {
        return controller.getPrenotazioniFiltrate(null, null, null).size();
    }

    private void aggiornaTabella() {
    }

    private void costruisciUI() {
    }

    private void eliminaPrenotazione() {
    }

    private void apriDialogModificaPrenotazione() {
    }

    private void apriDialogDisponibilita() 
    }

    private void apriDialogNuovaPrenotazione() {
    }

    private void mostraErrore(String msg) {
    }

    private void mostraInfo(String msg) {
    }
}/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package it.unisa.diem.ingegneriadelsoftware.view;

/**
 *
 * @author aurora
 */
public class PrenotazioniView {
    
}
