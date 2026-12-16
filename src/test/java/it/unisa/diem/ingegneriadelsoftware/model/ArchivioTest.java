package it.unisa.diem.ingegneriadelsoftware.model;
import org.junit.jupiter.api.Test; import static org.junit.jupiter.api.Assertions.*;
class ArchivioTest {
 @Test void esponeCollezioniModificabili(){ 
    Archivio a=new Archivio(); 
    Aula aula=new Aula("A1","Lab","E",0,20); 
    Docente d=new Docente("a@u.it","Anna","Rossi"); 
    a.getAule().put("a1",aula); 
    a.getDocenti().put("a@u.it",d); 
    assertSame(aula,a.getAule().get("a1")); 
    assertSame(d,a.getDocenti().get("a@u.it")); 
    assertNotNull(a.getPrenotazioni()); }
}
