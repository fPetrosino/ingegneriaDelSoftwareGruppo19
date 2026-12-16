package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test; import java.time.*; import static org.junit.jupiter.api.Assertions.*;
class PrenotazioneTest {
 private final Aula aula=new Aula("A1","Lab","Ed A",0,30); 
 private final Docente docente=new Docente("a@u.it","Anna","Rossi"); 
 private final LocalDate data=LocalDate.of(2026,12,15);
 private Prenotazione p(LocalDate d, LocalTime i, LocalTime f){ 
     return new Prenotazione(aula,docente,TipoAttivita.LEZIONE,"Fisica",d,i,f,null); }
 
 @Test void costruttoreEGetter(){ 
    Prenotazione p=p(data,LocalTime.of(9,0),LocalTime.of(10,0)); 
    assertNotNull(p.getId()); 
    assertEquals(aula,p.getAula()); 
    assertEquals(docente,p.getDocente()); 
    assertEquals(TipoAttivita.LEZIONE,p.getTipoAttivita()); 
    assertEquals("Fisica",p.getDenominazione()); 
    assertEquals(data,p.getData()); assertFalse(p.isRicorrente()); }
 
 @Test void rilevaSovrapposizioneStessoGiorno(){ 
    assertTrue(p(data,LocalTime.of(9,0),LocalTime.of(10,0)).siSovrappone(data,LocalTime.of(9,30),LocalTime.of(10,30))); }
 
 @Test void nonRilevaSovrapposizioneGiornoDiversoOIntervalliConsecutivi(){ 
    Prenotazione p=p(data,LocalTime.of(9,0),LocalTime.of(10,0)); 
    assertFalse(p.siSovrappone(data.plusDays(1),LocalTime.of(9,30),LocalTime.of(10,30))); 
    assertFalse(p.siSovrappone(data,LocalTime.of(10,0),LocalTime.of(11,0))); }
 
 @Test void prenotazioneRicorrenteRiconosciuta(){ 
    SerieRicorrente s=new SerieRicorrente(data,data.plusWeeks(2)); 
    Prenotazione p=new Prenotazione(aula,docente,TipoAttivita.LEZIONE,"Fisica",data,LocalTime.of(9,0),LocalTime.of(10,0),s); 
    assertTrue(p.isRicorrente()); assertSame(s,p.getSerieRicorrente()); }
 
 @Test void ordinamentoCronologico(){ 
    Prenotazione tardi=p(data,LocalTime.of(11,0),LocalTime.NOON), presto=p(data,LocalTime.of(9,0),LocalTime.of(10,0)); 
    assertTrue(presto.compareTo(tardi)<0); }
}
