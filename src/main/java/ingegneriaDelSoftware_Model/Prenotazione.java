package ingegneriaDelSoftware_Model;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Prenotazione {
    private Aula aula;
    private LocalDateTime dataOraInizio;
    private LocalDateTime dataOraFine;
    private Docente docente;
    private String tipoAttivita;
    private String nomeAttivita;
    private boolean ricorrenza;
    private LocalDate dataFineRicorrenza;
        
        public Prenotazione(Aula aula, LocalDateTime dataOraInizio, LocalDateTime dataOraFine, Docente docente, String tipoAttivita, String nomeAttivita, boolean ricorrenza, LocalDate dataFineRicorrenza) {
            this.aula=aula;
        }

}
