package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class TipoAttivitaTest {
 @Test void enumContieneTipiPrevisti(){
    assertArrayEquals(new TipoAttivita[]{TipoAttivita.LEZIONE,TipoAttivita.ESAME,TipoAttivita.SEMINARIO,TipoAttivita.RICEVIMENTO,TipoAttivita.ALTRO},TipoAttivita.values());}
 
 @Test void conversioneNomeEnum(){
     assertEquals(TipoAttivita.LEZIONE,TipoAttivita.valueOf("LEZIONE"));}
}
