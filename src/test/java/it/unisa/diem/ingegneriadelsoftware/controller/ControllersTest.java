package it.unisa.diem.ingegneriadelsoftware.controller;

import it.unisa.diem.ingegneriadelsoftware.*;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.service.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.*;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class ControllersTest {

    private Archivio archivio;
    private TestSupport.RepositoryMemoria repo;
    private GestoreAule ga;
    private GestoreDocenti gd;
    private GestorePrenotazioni gp;

    @BeforeEach
    void setup() throws Exception {
        archivio = new Archivio();
        repo = new TestSupport.RepositoryMemoria();
        ga = new GestoreAule(archivio, repo);
        gd = new GestoreDocenti(archivio, repo);
        gp = new GestorePrenotazioni(archivio, repo, new GestoreConflitti());
        ga.inserisciAula(new Aula("A1", "Lab", "Ed A", 0, 30));
        gd.inserisciDocente(new Docente("a@uni.it", "Anna", "Rossi"));
    }

    @Test
    void controllerAuleConverteCampiENotifica() throws Exception {
        AuleController c = new AuleController(ga);
        final int[] n = {0};
        
        c.setOnDatiModificati(() -> n[0]++);
        c.inserisciAula("A2", "Aula", "Ed B", "1", "40");
        
        assertEquals(1, n[0]);
        assertEquals(2, c.getTutteAule().size());
        assertEquals(1, c.cercaAule("A1", null, "", "20").size());
        assertThrows(DominioException.class, () -> c.cercaAule(null, null, "piano", ""));
    }

    @Test
    void controllerDocentiNotificaEInserisce() throws Exception {
        DocentiController c = new DocentiController(gd);
        final int[] n = {0};
        
        c.setOnDatiModificati(() -> n[0]++);
        c.inserisciDocente("b@uni.it", "Luca", "Verdi");
        
        assertEquals(1, n[0]);
        assertEquals(2, c.getDocentiOrdinati().size());
        assertEquals(1, c.cercaDocenti("verdi").size());
    }

    @Test
    void controllerPrenotazioniConverteOraECrea() throws Exception {
        PrenotazioniController c = new PrenotazioniController(gp, ga, gd);
        Aula a = c.getTutteAule().get(0);
        Docente d = c.getTuttiDocenti().get(0);
        LocalDate data = LocalDate.of(2026, 12, 15);
        
        c.salvaPrenotazione(a, d, TipoAttivita.LEZIONE, "Fisica", data, "09:00", "10:00", false, null);
        
        assertEquals(1, c.getPrenotazioniFiltrate(a, d, data).size());
        assertThrows(DominioException.class, () -> c.cercaAuleDisponibili(data, "ora", "10:00"));
    }

    @Test
    void controllerPrenotazioniRifiutaCancellazioneNulla() {
        PrenotazioniController c = new PrenotazioniController(gp, ga, gd);
        
        assertThrows(DominioException.class, () -> c.cancellaSingola(null));
        assertThrows(DominioException.class, () -> c.cancellaInteraSerie(null));
    }

    @Test
    void mainControllerEsponeControllerRicevuti() {
        AuleController a = new AuleController(ga);
        DocentiController d = new DocentiController(gd);
        PrenotazioniController p = new PrenotazioniController(gp, ga, gd);
        MainController m = new MainController(a, d, p);
        
        assertSame(a, m.getAuleController());
        assertSame(d, m.getDocentiController());
        assertSame(p, m.getPrenotazioniController());
    }
}