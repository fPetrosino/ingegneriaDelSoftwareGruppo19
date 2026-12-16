package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.*;
import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.*;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class GestorePrenotazioniTest {

    private Archivio archivio;
    private TestSupport.RepositoryMemoria repo;
    private GestorePrenotazioni g;
    private Aula a1, a2;
    private Docente d1, d2;
    private LocalDate data;

    @BeforeEach
    void setup() {
        archivio = new Archivio();
        repo = new TestSupport.RepositoryMemoria();
        g = new GestorePrenotazioni(archivio, repo, new GestoreConflitti());

        a1 = new Aula("A1", "Lab", "E", 0, 30);
        a2 = new Aula("A2", "Aula", "E", 1, 50);
        d1 = new Docente("a@u.it", "Anna", "Rossi");
        d2 = new Docente("b@u.it", "Luca", "Verdi");

        archivio.getAule().put("a1", a1);
        archivio.getAule().put("a2", a2);
        archivio.getDocenti().put("a@u.it", d1);
        archivio.getDocenti().put("b@u.it", d2);

        data = LocalDate.of(2026, 12, 15);
    }

    @Test
    void creaPrenotazioneSingola() throws Exception {
        g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, " Fisica ", data, LocalTime.of(9, 0), LocalTime.of(10, 0));

        assertEquals(1, archivio.getPrenotazioni().size());
        assertEquals("Fisica", archivio.getPrenotazioni().get(0).getDenominazione());
        assertFalse(archivio.getPrenotazioni().get(0).isRicorrente());
        assertEquals(1, repo.getSalvataggi());
    }

    @Test
    void rifiutaConflittoAulaODocente() throws Exception {
        g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "Fisica", data, LocalTime.of(9, 0), LocalTime.of(10, 0));

        assertThrows(ConflittoPrenotazioneException.class,
                () -> g.creaPrenotazioneSingola(a1, d2, TipoAttivita.ESAME, "Esame", data, LocalTime.of(9, 30), LocalTime.of(10, 30)));
        assertThrows(ConflittoPrenotazioneException.class,
                () -> g.creaPrenotazioneSingola(a2, d1, TipoAttivita.ESAME, "Esame", data, LocalTime.of(9, 30), LocalTime.of(10, 30)));
    }

    @Test
    void rifiutaIntervalloNonValidoERiferimentiAssenti() {
        assertThrows(ValidazioneException.class,
                () -> g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(10, 0), LocalTime.of(9, 0)));
        assertThrows(ValidazioneException.class,
                () -> g.creaPrenotazioneSingola(new Aula("X", "X", "E", 0, 2), d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0)));
    }

    @Test
    void creaRicorrenzaSettimanale() throws Exception {
        g.creaPrenotazioneRicorrente(a1, d1, TipoAttivita.LEZIONE, "Matematica", data, LocalTime.of(9, 0), LocalTime.of(10, 0), data.plusWeeks(2));

        assertEquals(3, archivio.getPrenotazioni().size());
        assertTrue(archivio.getPrenotazioni().stream().allMatch(Prenotazione::isRicorrente));
        assertSame(archivio.getPrenotazioni().get(0).getSerieRicorrente(), archivio.getPrenotazioni().get(2).getSerieRicorrente());
    }

    @Test
    void ricorrenzaInConflittoNonInserisceNessunaOccorrenza() throws Exception {
        g.creaPrenotazioneSingola(a1, d2, TipoAttivita.ESAME, "Esame", data.plusWeeks(1), LocalTime.of(9, 0), LocalTime.of(10, 0));

        assertThrows(ConflittoPrenotazioneException.class,
                () -> g.creaPrenotazioneRicorrente(a1, d1, TipoAttivita.LEZIONE, "Corso", data, LocalTime.of(9, 0), LocalTime.of(10, 0), data.plusWeeks(2)));
        assertEquals(1, archivio.getPrenotazioni().size());
    }

    @Test
    void rifiutaFineRicorrenzaPrecedente() {
        assertThrows(ValidazioneException.class,
                () -> g.creaPrenotazioneRicorrente(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0), data.minusDays(1)));
    }

    @Test
    void cercaAuleDisponibili() throws Exception {
        g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0));

        assertEquals(1, g.cercaAuleDisponibili(data, LocalTime.of(9, 0), LocalTime.of(10, 0)).size());
        assertEquals(a2, g.cercaAuleDisponibili(data, LocalTime.of(9, 0), LocalTime.of(10, 0)).get(0));
    }

    @Test
    void filtraPrenotazioniPerAulaDocenteData() throws Exception {
        g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0));
        g.creaPrenotazioneSingola(a2, d2, TipoAttivita.ESAME, "Y", data.plusDays(1), LocalTime.of(9, 0), LocalTime.of(10, 0));

        assertEquals(1, g.getPrenotazioniFiltrate(a1, null, null).size());
        assertEquals(1, g.getPrenotazioniFiltrate(null, d2, null).size());
        assertEquals(1, g.getPrenotazioniFiltrate(null, null, data).size());
    }

    @Test
    void eliminaPrenotazioneSingola() throws Exception {
        g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0));
        int id = archivio.getPrenotazioni().get(0).getId();

        g.cancellaPrenotazioneSingola(id);

        assertTrue(archivio.getPrenotazioni().isEmpty());
        assertThrows(EntitaNonTrovataException.class, () -> g.cancellaPrenotazioneSingola(id));
    }

    @Test
    void eliminaSerieCompletaEFutura() throws Exception {
        g.creaPrenotazioneRicorrente(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0), data.plusWeeks(3));
        int id = archivio.getPrenotazioni().get(0).getSerieRicorrente().getIdSerie();

        assertEquals(2, g.cancellaSerieFutura(id, data.plusWeeks(2)));
        assertEquals(2, archivio.getPrenotazioni().size());
        assertEquals(2, g.cancellaInteraSerie(id));
        assertTrue(archivio.getPrenotazioni().isEmpty());
    }

    @Test
    void errorePersistenzaPropagato() {
        repo.setErrore(true);

        assertThrows(PersistenzaException.class,
                () -> g.creaPrenotazioneSingola(a1, d1, TipoAttivita.LEZIONE, "X", data, LocalTime.of(9, 0), LocalTime.of(10, 0)));
    }
}