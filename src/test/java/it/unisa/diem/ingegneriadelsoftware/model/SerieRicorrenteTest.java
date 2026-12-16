package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test; import java.time.*; import java.util.*; import static org.junit.jupiter.api.Assertions.*;
class SerieRicorrenteTest {
 @Test void generaOccorrenzeSettimanaliIncluseLeEstreme(){ 
    LocalDate i=LocalDate.of(2026,1,5); SerieRicorrente s=new SerieRicorrente(i,i.plusDays(15)); 
    assertEquals(Arrays.asList(i,i.plusWeeks(1),i.plusWeeks(2)),s.generaDateOccorrenze()); }
 
 @Test void dataFinePrimaDellInizioRestituisceListaVuota(){ 
    LocalDate i=LocalDate.of(2026,1,10); 
    assertTrue(new SerieRicorrente(i,i.minusDays(1)).generaDateOccorrenze().isEmpty()); }
 
 @Test void getterIdDate(){ 
    LocalDate i=LocalDate.of(2026,2,2), f=i.plusDays(20); 
    SerieRicorrente s=new SerieRicorrente(9001,i,f); 
    assertEquals(9001,s.getIdSerie()); 
    assertEquals(i,s.getDataInizio()); 
    assertEquals(f,s.getDataFine()); }
}
