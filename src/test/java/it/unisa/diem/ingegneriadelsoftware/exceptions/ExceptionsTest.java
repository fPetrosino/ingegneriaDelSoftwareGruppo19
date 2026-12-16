package it.unisa.diem.ingegneriadelsoftware.exceptions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ExceptionsTest {

    @Test
    void dominioExceptionConservaMessaggioECausa() {
        Exception causa = new Exception("causa");
        DominioException e = new DominioException("errore", causa);

        assertEquals("errore", e.getMessage());
        assertSame(causa, e.getCause());
    }

    @Test
    void eccezioniSpecializzateDerivanoDaDominio() {
        assertTrue(new ValidazioneException("x") instanceof DominioException);
        assertTrue(new ConflittoPrenotazioneException("x") instanceof DominioException);
        assertTrue(new EntitaNonTrovataException("x") instanceof DominioException);
        assertTrue(new PersistenzaException("x", new Exception()) instanceof DominioException);
    }
}