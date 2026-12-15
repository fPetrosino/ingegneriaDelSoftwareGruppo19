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
        try {
            Path dir = Paths.get(cartella);
            Files.createDirectories(dir);
            salvaAule(archivio, dir.resolve("aule.txt"));
            salvaDocenti(archivio, dir.resolve("docenti.txt"));
            salvaPrenotazioni(archivio, dir.resolve("prenotazioni.txt"));
        } catch (IOException | RuntimeException e) {
            throw new PersistenzaException("Errore durante il salvataggio dei file", e);
        }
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
        Archivio archivio = new Archivio();
        Path dir = Paths.get(cartella);
        if (!Files.exists(dir)) return archivio;
        try {
            caricaAule(archivio, dir.resolve("aule.txt"));
            caricaDocenti(archivio, dir.resolve("docenti.txt"));
            caricaPrenotazioni(archivio, dir.resolve("prenotazioni.txt"));
            return archivio;
        } catch (IOException | RuntimeException e) {
            throw new PersistenzaException("Errore durante il caricamento dei file. Controllare il formato dei dati.", e);
        }
    }

    private void salvaAule(Archivio a, Path file) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file.toFile()))) {
            for (Aula x : a.getAule().values()) {
                w.write(campo(x.getCodice()) + ";" + campo(x.getNome()) + ";" + campo(x.getEdificio())
                        + ";" + x.getPiano() + ";" + x.getCapienza());
                w.newLine();
            }
        }
    }

    private void salvaDocenti(Archivio a, Path file) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file.toFile()))) {
            for (Docente d : a.getDocenti().values()) {
                w.write(campo(d.getEmail()) + ";" + campo(d.getNome()) + ";" + campo(d.getCognome()));
                w.newLine();
            }
        }
    }

    private void salvaPrenotazioni(Archivio a, Path file) throws IOException {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(file.toFile()))) {
            for (Prenotazione p : a.getPrenotazioni()) {
                SerieRicorrente s = p.getSerieRicorrente();
                String idSerie = s == null ? "" : String.valueOf(s.getIdSerie());
                String inizioSerie = s == null ? "" : s.getDataInizio().toString();
                String fineSerie = s == null ? "" : s.getDataFine().toString();
                w.write(p.getId() + ";" + campo(p.getAula().getCodice()) + ";"
                        + campo(p.getDocente().getEmail()) + ";" + p.getTipoAttivita().name() + ";" + campo(p.getDenominazione()) + ";" + p.getData() + ";" + p.getOraInizio() + ";" + p.getOraFine() + ";" + campo(idSerie) + ";" + inizioSerie + ";" + fineSerie);
                w.newLine();
            }
        }
    }

    private void caricaAule(Archivio a, Path file) throws IOException {
        if (!Files.exists(file)) return;
        try (BufferedReader r = new BufferedReader(new FileReader(file.toFile()))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] c = line.split(";", -1);
                if (c.length != 5) throw new IOException("Riga aula non valida: " + line);
                Aula x = new Aula(c[0], c[1], c[2], Integer.parseInt(c[3]), Integer.parseInt(c[4]));
                a.getAule().put(x.getCodice().toLowerCase(), x);
            }
        }
    }

    private void caricaDocenti(Archivio a, Path file) throws IOException {
        if (!Files.exists(file)) return;
        try (BufferedReader r = new BufferedReader(new FileReader(file.toFile()))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] c = line.split(";", -1);
                if (c.length != 3) throw new IOException("Riga docente non valida: " + line);
                Docente d = new Docente(c[0], c[1], c[2]);
                a.getDocenti().put(d.getEmail().toLowerCase(), d);
            }
        }
    }

    private void caricaPrenotazioni(Archivio a, Path file) throws IOException {
        if (!Files.exists(file)) return;
        Map<Integer, SerieRicorrente> serie = new HashMap<>();
        try (BufferedReader r = new BufferedReader(new FileReader(file.toFile()))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] c = line.split(";", -1);
                if (c.length != 11) throw new IOException("Riga prenotazione non valida: " + line);
                Aula aula = a.getAule().get(c[1].toLowerCase());
                Docente docente = a.getDocenti().get(c[2].toLowerCase());
                if (aula == null || docente == null) throw new IOException("Aula o docente non trovato per la prenotazione: " + c[0]);
                SerieRicorrente s = null;
                if (!c[8].isEmpty()) {
                    int idSerie = Integer.parseInt(c[8]);
                    s = serie.get(idSerie);
                    if (s == null) {
                        s = new SerieRicorrente(Integer.parseInt(c[8]), LocalDate.parse(c[9]), LocalDate.parse(c[10]));
                        serie.put(idSerie, s);
                    }
                }
                Prenotazione p = new Prenotazione(Integer.parseInt(c[0]), aula, docente, TipoAttivita.valueOf(c[3]),
                        c[4], LocalDate.parse(c[5]), LocalTime.parse(c[6]), LocalTime.parse(c[7]), s);
                a.getPrenotazioni().add(p);
            }
        }
    }
    
    private String campo(String valore) {
        if (valore == null) return "";
        return valore.replace(";", ",").replace("\r", " ").replace("\n", " ");
    }
}