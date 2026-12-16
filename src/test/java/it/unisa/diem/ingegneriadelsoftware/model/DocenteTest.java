package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test; import java.util.*; import static org.junit.jupiter.api.Assertions.*;
class DocenteTest {
 @Test void getterSetter(){ 
    Docente d=new Docente("a@uni.it","Anna","Rossi"); 
    assertEquals("a@uni.it",d.getEmail()); 
    d.setNome("Maria"); 
    d.setCognome("Bianchi"); 
    assertEquals("Maria",d.getNome()); 
    assertEquals("Bianchi",d.getCognome()); }
 
 @Test void uguaglianzaBasataSuEmailIgnoraMaiuscole(){
    Docente a=new Docente("A@UNI.IT","Anna","Rossi"), b=new Docente("a@uni.it","Luca","Verdi"); 
    assertEquals(a,b); 
    assertEquals(a.hashCode(),b.hashCode()); }
 
 @Test void ordinamentoPerCognomePoiNome(){ 
    Docente b=new Docente("b@u.it","Luca","Verdi"), a=new Docente("a@u.it","Anna","Bianchi"); 
    List<Docente> l=Arrays.asList(b,a); 
    Collections.sort(l); assertEquals(a,l.get(0)); }
 
 @Test void toStringContieneEmail(){ 
    assertTrue(new Docente("a@u.it","Anna","Rossi").toString().contains("a@u.it")); }
}
