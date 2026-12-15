package it.unisa.diem.ingegneriadelsoftware;

import it.unisa.diem.ingegneriadelsoftware.exceptions.PersistenzaException;
import it.unisa.diem.ingegneriadelsoftware.model.Archivio;
import it.unisa.diem.ingegneriadelsoftware.persistence.ArchivioRepository;

/** Repository in memoria utilizzato dai test dei servizi. */
public class TestSupport {
    public static class RepositoryMemoria implements ArchivioRepository {
        private int salvataggi;
        private boolean errore;
        @Override public void salva(Archivio archivio) throws PersistenzaException {
            if (errore) throw new PersistenzaException("Errore simulato", new Exception("test"));
            salvataggi++;
        }
        @Override public Archivio carica() { return new Archivio(); }
        public int getSalvataggi() { return salvataggi; }
        public void setErrore(boolean errore) { this.errore = errore; }
    }
}
