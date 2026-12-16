package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.*;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class GestoreDocentiTest {

    private Archivio archivio;
    private TestSupport.RepositoryMemoria repo;
    private GestoreDocenti g;

    @BeforeEach
    void setup() {
        archivio = new Archivio();
        repo = new TestSupport.RepositoryMemoria();
        g = new GestoreDocenti(archivio, repo);
    }

    @Test
    void inserisceDocenteESalva() throws Exception {
        Docente d = new Docente("a@uni.it", "Anna", "Rossi");
        g.inserisciDocente(d);

        assertSame(d, archivio.getDocenti().get("a@uni.it"));
        assertEquals(1, repo.getSalvataggi());
    }

    @Test
    void rifiutaEmailNonValidaEDuplicata() throws Exception {
        assertThrows(ValidazioneException.class, () -> g.inserisciDocente(new Docente("no-email", "A", "B")));

        g.inserisciDocente(new Docente("a@uni.it", "A", "B"));
        assertThrows(ValidazioneException.class, () -> g.inserisciDocente(new Docente("A@UNI.IT", "C", "D")));
    }

    @Test
    void modificaDocente() throws Exception {
        g.inserisciDocente(new Docente("a@uni.it", "Anna", "Rossi"));
        g.modificaDocente("A@UNI.IT", "Maria", "Bianchi");

        assertEquals("Maria", archivio.getDocenti().get("a@uni.it").getNome());
    }

    @Test
    void ordinaECercaDocenti() throws Exception {
        g.inserisciDocente(new Docente("v@u.it", "Luca", "Verdi"));
        g.inserisciDocente(new Docente("b@u.it", "Anna", "Bianchi"));

        assertEquals("Bianchi", g.getDocentiOrdinati().get(0).getCognome());
        assertEquals(1, g.cercaDocenti("ver").size());
    }

    @Test
    void eliminaDocente() throws Exception {
        g.inserisciDocente(new Docente("a@uni.it", "Anna", "Rossi"));
        g.eliminaDocente("a@uni.it");

        assertTrue(archivio.getDocenti().isEmpty());
        assertThrows(EntitaNonTrovataException.class, () -> g.eliminaDocente("a@uni.it"));
    }
}