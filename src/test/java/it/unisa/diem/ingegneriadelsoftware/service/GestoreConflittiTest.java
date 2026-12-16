package it.unisa.diem.ingegneriadelsoftware.service;

import it.unisa.diem.ingegneriadelsoftware.model.*;
import it.unisa.diem.ingegneriadelsoftware.exceptions.*;
import org.junit.jupiter.api.Test;
import java.time.*;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

class GestoreConflittiTest {

    private final GestoreConflitti g = new GestoreConflitti();
    private final LocalDate data = LocalDate.of(2026, 12, 15);
    private final Aula a1 = new Aula("A1", "Lab", "E", 0, 20);
    private final Aula a2 = new Aula("A2", "Aula", "E", 1, 30);
    private final Docente d1 = new Docente("a@u.it", "Anna", "Rossi");
    private final Docente d2 = new Docente("b@u.it", "Luca", "Verdi");

    private Prenotazione p(Aula a, Docente d) {
        return new Prenotazione(a, d, TipoAttivita.LEZIONE, "Corso", data, LocalTime.of(9, 0), LocalTime.of(10, 0), null);
    }

    @Test
    void rifiutaStessaAulaAncheConDocenteDiverso() {
        assertThrows(ConflittoPrenotazioneException.class,
                () -> g.verificaDisponibilita(Arrays.asList(p(a1, d1)), a1, d2, data, LocalTime.of(9, 30), LocalTime.of(10, 30)));
    }

    @Test
    void rifiutaStessoDocenteAncheInAulaDiversa() {
        assertThrows(ConflittoPrenotazioneException.class,
                () -> g.verificaDisponibilita(Arrays.asList(p(a1, d1)), a2, d1, data, LocalTime.of(9, 30), LocalTime.of(10, 30)));
    }

    @Test
    void consenteAulaEOrarioLiberi() {
        assertDoesNotThrow(
                () -> g.verificaDisponibilita(Arrays.asList(p(a1, d1)), a2, d2, data, LocalTime.of(9, 0), LocalTime.of(10, 0)));
    }

    @Test
    void aulaLiberaRestituisceBooleanoCorretto() {
        List<Prenotazione> l = Arrays.asList(p(a1, d1));

        assertFalse(g.isAulaLibera(l, a1, data, LocalTime.of(9, 30), LocalTime.of(9, 45)));
        assertTrue(g.isAulaLibera(l, a2, data, LocalTime.of(9, 30), LocalTime.of(9, 45)));
    }
}