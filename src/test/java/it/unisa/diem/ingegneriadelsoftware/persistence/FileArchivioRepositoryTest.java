package it.unisa.diem.ingegneriadelsoftware.persistence;

import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.*;
import java.time.*;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

class FileArchivioRepositoryTest {

    @TempDir
    Path directory;

    @Test
    void salvaECaricaArchivioCompleto() throws Exception {
        Path dir = directory.resolve("archivio");
        FileArchivioRepository repo = new FileArchivioRepository(dir.toString());

        Archivio archivio = new Archivio();
        Aula aula = new Aula("A1", "Laboratorio", "Edificio A", 1, 35);
        Docente docente = new Docente("a@uni.it", "Anna", "Rossi");
        archivio.getAule().put("a1", aula);
        archivio.getDocenti().put("a@uni.it", docente);

        LocalDate data = LocalDate.of(2026, 12, 15);
        SerieRicorrente serie = new SerieRicorrente(700, data, data.plusWeeks(1));
        archivio.getPrenotazioni().add(new Prenotazione( 800, aula, docente, TipoAttivita.LEZIONE, "Fisica", data, LocalTime.of(9, 0), LocalTime.of(10, 0), serie));

        repo.salva(archivio);
        Archivio letto = repo.carica();

        assertEquals(1, letto.getAule().size());
        assertEquals(1, letto.getDocenti().size());
        assertEquals(1, letto.getPrenotazioni().size());

        Prenotazione p = letto.getPrenotazioni().get(0);
        assertEquals("A1", p.getAula().getCodice());
        assertEquals("a@uni.it", p.getDocente().getEmail());
        assertEquals(700, p.getSerieRicorrente().getIdSerie());
        assertEquals(800, p.getId());
    }

    @Test
    void cartellaInesistenteRestituisceArchivioVuoto() throws Exception {
        Archivio archivio = new FileArchivioRepository(directory.resolve("inesistente").toString()).carica();
        assertTrue(archivio.getAule().isEmpty());
        assertTrue(archivio.getDocenti().isEmpty());
        assertTrue(archivio.getPrenotazioni().isEmpty());
    }

    @Test
    void caratteriSeparatoreNeiTestiNonRomponoFile() throws Exception {
        FileArchivioRepository repo = new FileArchivioRepository(directory.resolve("escape").toString());
        Archivio archivio = new Archivio();
        Aula aula = new Aula("A1", "Lab; grande", "Ed A", 0, 20);
        archivio.getAule().put("a1", aula);
        repo.salva(archivio);
        assertEquals("Lab, grande", repo.carica().getAule().get("a1").getNome());
    }

    @Test
    void fileConFormatoNonValidoGeneraPersistenzaException() throws Exception {
        Path dir = directory.resolve("errato");
        Files.createDirectories(dir);
        Files.write(dir.resolve("aule.txt"), Collections.singletonList("riga;non;valida"));
        assertThrows(PersistenzaException.class, () -> new FileArchivioRepository(dir.toString()).carica());
    }
}