package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.*;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class GestoreAuleTest {

    private Archivio archivio;
    private TestSupport.RepositoryMemoria repo;
    private GestoreAule g;

    @BeforeEach
    void setup() {
        archivio = new Archivio();
        repo = new TestSupport.RepositoryMemoria();
        g = new GestoreAule(archivio, repo);
    }

    @Test
    void inserisceAulaESalva() throws Exception {
        Aula a = new Aula("A1", "Lab", "Ed A", 0, 30);
        g.inserisciAula(a);

        assertSame(a, archivio.getAule().get("a1"));
        assertEquals(1, repo.getSalvataggi());
    }

    @Test
    void rifiutaDuplicatoIgnorandoMaiuscole() throws Exception {
        g.inserisciAula(new Aula("A1", "Lab", "E", 0, 20));

        assertThrows(ValidazioneException.class, () -> g.inserisciAula(new Aula("a1", "Altro", "E", 0, 20)));
    }

    @Test
    void rifiutaDatiNonValidi() {
        assertThrows(ValidazioneException.class, () -> g.inserisciAula(new Aula("A1", " ", "E", 0, 20)));
        assertThrows(ValidazioneException.class, () -> g.inserisciAula(new Aula("A2", "Lab", "E", 0, 0)));
    }

    @Test
    void modificaAula() throws Exception {
        g.inserisciAula(new Aula("A1", "Lab", "E", 0, 20));
        g.modificaAula("A1", "Aula grande", "Ed B", 2, 50);

        Aula a = archivio.getAule().get("a1");
        assertEquals("Aula grande", a.getNome());
        assertEquals(50, a.getCapienza());
    }

    @Test
    void cercaConFiltri() throws Exception {
        g.inserisciAula(new Aula("A1", "Laboratorio", "Ed A", 0, 20));
        g.inserisciAula(new Aula("B1", "Aula studio", "Ed B", 1, 50));

        assertEquals(1, g.cercaAule("lab", null, null, 15).size());
        assertEquals(1, g.cercaAule(null, "ed b", 1, 40).size());
        assertThrows(ValidazioneException.class, () -> g.cercaAule(null, null, null, -1));
    }

    @Test
    void eliminaAula() throws Exception {
        g.inserisciAula(new Aula("A1", "Lab", "E", 0, 20));
        g.eliminaAula("A1");

        assertTrue(archivio.getAule().isEmpty());
        assertThrows(EntitaNonTrovataException.class, () -> g.eliminaAula("A1"));
    }
}