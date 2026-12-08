package it.unisa.diem.ingegneriadelsoftware.app;

import it.unisa.diem.ingegneriadelsoftware.controller.AuleController;
import it.unisa.diem.ingegneriadelsoftware.controller.DocentiController;
import it.unisa.diem.ingegneriadelsoftware.controller.MainController;
import it.unisa.diem.ingegneriadelsoftware.controller.PrenotazioniController;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;
import it.unisa.diem.ingegneriadelsoftware.persistence.FileArchivioRepository;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreAule;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreConflitti;
import it.unisa.diem.ingegneriadelsoftware.service.GestoreDocenti;
import it.unisa.diem.ingegneriadelsoftware.service.GestorePrenotazioni;
import it.unisa.diem.ingegneriadelsoftware.view.AuleView;
import it.unisa.diem.ingegneriadelsoftware.view.DocentiView;
import it.unisa.diem.ingegneriadelsoftware.view.MainView;
import it.unisa.diem.ingegneriadelsoftware.view.PrenotazioniView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * @brief Classe principale dell'applicazione JavaFX.
 *
 * Si occupa di creare e collegare tutti gli oggetti dell'applicazione
 * (repository, gestori, controller e viste) e di aprire la finestra principale.
 */
public class MainApp extends Application {
    private static final String PERCORSO_ARCHIVIO = "data";

    /**
     * @brief Avvia l'applicazione e mostra la finestra principale.
     *
     * Carica l'archivio dalla cartella "data", crea i gestori, i controller e le viste,
     * collega gli aggiornamenti tra le schermate e infine imposta la scena sullo stage.
     * @param stage finestra principale fornita da JavaFX
     * @throws Exception se il caricamento dell'archivio o del foglio di stile non va a buon fine
     */
    @Override
    public void start(Stage stage) throws Exception {
    }

    /**
     * @brief Punto di ingresso del programma: lancia l'applicazione JavaFX.
     * @param args argomenti da riga di comando (non utilizzati)
     */
    public static void main(String[] args) {
        
}/*
 