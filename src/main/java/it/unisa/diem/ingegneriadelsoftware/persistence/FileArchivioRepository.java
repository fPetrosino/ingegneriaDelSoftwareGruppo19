package it.unisa.diem.ingegneriadelsoftware.persistence;

import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @brief Salva l'archivio in tre file di testo: aule.txt, docenti.txt e prenotazioni.txt.
 *
 * Ogni riga è un elemento e i campi sono separati da ";". Nelle prenotazioni vengono salvati
 * solo il codice dell'aula e l'e-mail del docente, e al caricamento i riferimenti vengono ricostruiti.
 * Non viene usata la serializzazione Java.
 */
public class FileArchivioRepository implements ArchivioRepository {
    private final String cartella;

    /**
     * @brief Crea il repository che lavora nella cartella indicata.
     * @param cartella percorso della cartella in cui si trovano i file (es. "data")
     */
    public FileArchivioRepository(String cartella) {
        this.cartella = cartella;
    }

    /**
     * @brief Scrive aule, docenti e prenotazioni nei rispettivi file, creando la cartella se non esiste.
     *
     * Eventuali ";" o a capo presenti nei testi vengono sostituiti per non rovinare il formato del file.
     * @param archivio archivio da salvare
     * @throws PersistenzaException se c'è un errore di scrittura
     */
    @Override
    public void salva(Archivio archivio) throws PersistenzaException {
    }

    /**
     * @brief Legge i tre file e ricostruisce l'archivio.
     *
     * Se la cartella non esiste restituisce un archivio vuoto (primo avvio).
     * Le aule e i docenti vengono letti prima delle prenotazioni, perché queste fanno riferimento a loro.
     * @return archivio caricato, oppure vuoto se non ci sono dati
     * @throws PersistenzaException se un file non è leggibile o contiene righe non valide
     */
    @Override
    public Archivio carica() throws PersistenzaException {
    }

    private void salvaAule(Archivio a, Path file) throws IOException {
    }

    private void salvaDocenti(Archivio a, Path file) throws IOException {
    }

    private void salvaPrenotazioni(Archivio a, Path file) throws IOException {
            }

    private void caricaAule(Archivio a, Path file) throws IOException {
            }

    private void caricaDocenti(Archivio a, Path file) throws IOException {
           }

    private void caricaPrenotazioni(Archivio a, Path file) throws IOException {
        
    }
    private String campo(String valore) {
    }
}