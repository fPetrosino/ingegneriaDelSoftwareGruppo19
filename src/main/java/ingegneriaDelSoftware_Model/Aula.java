package ingegneriaDelSoftware_Model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Rappresenta un'aula del dipartimento universitario.
 */
public class Aula implements Serializable {
    private static final long serialVersionUID = 1L;

    private String codiceIdentificativo;
    private String nome;
    private int capienza;
    private String edificio;
    private int piano;

    /**
     * Costruisce una nuova aula verificando la validità dei parametri.
     *
     * @param codiceIdentificativo Codice alfanumerico univoco dell'aula.
     * @param nome Nome dell'aula.
     * @param capienza Capienza massima di posti a sedere (deve essere positiva).
     * @param edificio Edificio in cui si trova l'aula.
     * @param piano Piano dell'edificio.
     */
    public Aula(String codiceIdentificativo, String nome, int capienza, String edificio, int piano) {
        setCodiceIdentificativo(codiceIdentificativo);
        setNome(nome);
        setCapienza(capienza);
        setEdificio(edificio);
        setPiano(piano);
    }

    /**
     * Restituisce il codice identificativo univoco dell'aula.
     *
     * @return Codice identificativo univoco.
     */
    public String getCodiceIdentificativo() {
        return codiceIdentificativo;
    }

    /**
     * Restituisce il nome dell'aula.
     *
     * @return Nome dell'aula.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Restituisce la capienza massima dell'aula.
     *
     * @return Numero massimo di posti disponibili.
     */
    public int getCapienza() {
        return capienza;
    }

    /**
     * Restituisce l'edificio in cui si trova l'aula.
     *
     * @return Edificio dell'aula.
     */
    public String getEdificio() {
        return edificio;
    }

    /**
     * Restituisce il piano in cui si trova l'aula.
     *
     * @return Numero del piano.
     */
    public int getPiano() {
        return piano;
    }

    /**
     * Imposta il codice identificativo univoco dell'aula.
     *
     * @param codiceIdentificativo Nuovo codice identificativo (non nullo e non vuoto).
     */
    public void setCodiceIdentificativo(String codiceIdentificativo) {
        if (codiceIdentificativo == null || codiceIdentificativo.trim().isEmpty()) {
            throw new IllegalArgumentException("Errore nell'inserimento del codice");
        }
        this.codiceIdentificativo = codiceIdentificativo.trim();
    }

    /**
     * Imposta il nome dell'aula.
     *
     * @param nome Nuovo nome dell'aula (non nullo e non vuoto).
     */
    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Errore nell'inserimento dell'aula");
        }
        this.nome = nome.trim();
    }

    /**
     * Imposta la capienza massima dell'aula.
     *
     * @param capienza Nuova capienza massima (maggiore di zero).
     */
    public void setCapienza(int capienza) {
        if (capienza <= 0) {
            throw new IllegalArgumentException("Errore nell'inserimento della capienza");
        }
        this.capienza = capienza;
    }

    /**
     * Imposta l'edificio in cui si trova l'aula.
     *
     * @param edificio Nuovo edificio (non nullo e non vuoto).
     */
    public void setEdificio(String edificio) {
        if (edificio == null || edificio.trim().isEmpty()) {
            throw new IllegalArgumentException("Errore nell'inserimento dell'edificio");
        }
        this.edificio = edificio.trim();
    }

    /**
     * Imposta il piano in cui si trova l'aula.
     *
     * @param piano Nuovo piano dell'edificio.
     */
    public void setPiano(int piano) {
        this.piano = piano;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Aula aula = (Aula) o;
        return Objects.equals(codiceIdentificativo, aula.codiceIdentificativo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codiceIdentificativo);
    }

    @Override
    public String toString() {
        return codiceIdentificativo + " - " + nome + " (" + edificio + ", piano " + piano + ", capienza " + capienza + ")";
    }
}