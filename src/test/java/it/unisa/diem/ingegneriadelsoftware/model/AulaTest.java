package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AulaTest {
 @Test void costruttoreEGetter(){
    Aula a=new Aula("A1","Laboratorio","Edificio A",2,40); 
    assertEquals("A1",a.getCodice()); 
    assertEquals("Laboratorio",a.getNome()); 
    assertEquals("Edificio A",a.getEdificio()); 
    assertEquals(2,a.getPiano()); 
    assertEquals(40,a.getCapienza()); }
 
 @Test void setterModificanoAttributi(){
    Aula a=new Aula("A1","A","E",0,10); 
    a.setNome("B"); 
    a.setEdificio("F"); 
    a.setPiano(-1); 
    a.setCapienza(20); 
    assertEquals("B",a.getNome()); 
    assertEquals("F",a.getEdificio()); 
    assertEquals(-1,a.getPiano()); 
    assertEquals(20,a.getCapienza()); }
 
 @Test void uguaglianzaBasataSulCodiceIgnoraMaiuscole(){
    Aula a=new Aula("A1","Uno","E",0,10), b=new Aula("a1","Due","F",1,20); 
    assertEquals(a,b); 
    assertEquals(a.hashCode(),b.hashCode()); 
    assertNotEquals(a,new Aula("A2","Uno","E",0,10)); }
 
 @Test void toStringContieneInformazioni(){ 
    assertTrue(new Aula("A1","Lab","Ed A",1,30).toString().contains("Lab")); }
}
