package it.unisa.diem.ingegneriadelsoftware.model;

import java.util.Objects;

/**
 * @brief Rappresenta un'aula del dipartimento.
 *
 * Un'aula è identificata dal suo codice, che è univoco e non può essere modificato.
 */
public class Aula {
    private final String codice;
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;

    /**
     * @brief Crea una nuova aula.
     * @param codice codice identificativo univoco (es. "A1")
     * @param nome nome dell'aula
     * @param edificio edificio in cui si trova
     * @param piano piano dell'edificio
     * @param capienza numero massimo di posti
     */
    public Aula(String codice, String nome, String edificio, int piano, int capienza) {
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
    }

    /**
     * @brief Restituisce il codice dell'aula.
     * @return codice identificativo univoco
     */
    public String getCodice() { return codice; }
    /**
     * @brief Restituisce il nome dell'aula.
     * @return nome dell'aula
     */
    public String getNome() { return nome; }
    /**
     * @brief Cambia il nome dell'aula.
     * @param nome nuovo nome
     */
    public void setNome(String nome) { this.nome = nome; }
    /**
     * @brief Restituisce l'edificio in cui si trova l'aula.
     * @return nome dell'edificio
     */
    public String getEdificio() { return edificio; }
    /**
     * @brief Cambia l'edificio dell'aula.
     * @param edificio nuovo edificio
     */
    public void setEdificio(String edificio) { this.edificio = edificio; }
    /**
     * @brief Restituisce il piano in cui si trova l'aula.
     * @return numero del piano
     */
    public int getPiano() { return piano; }
    /**
     * @brief Cambia il piano dell'aula.
     * @param piano nuovo piano
     */
    public void setPiano(int piano) { this.piano = piano; }
    /**
     * @brief Restituisce la capienza dell'aula.
     * @return numero massimo di posti
     */
    public int getCapienza() { return capienza; }
    /**
     * @brief Cambia la capienza dell'aula.
     * @param capienza nuovo numero massimo di posti
     */
    public void setCapienza(int capienza) { this.capienza = capienza; }

    /**
     * @brief Due aule sono uguali se hanno lo stesso codice (senza distinguere maiuscole e minuscole).
     * @param o oggetto da confrontare
     * @return true se o è un'aula con lo stesso codice
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Aula)) return false;
        Aula aula = (Aula) o;
        return codice != null && codice.equalsIgnoreCase(aula.codice);
    }

    /**
     * @brief Calcola l'hash a partire dal codice in minuscolo, in modo coerente con equals().
     * @return hash dell'aula
     */
    @Override
    public int hashCode() {
        return Objects.hash(codice == null ? null : codice.toLowerCase());
    }

    /**
     * @brief Restituisce l'aula in forma leggibile, usata ad esempio nei menu a tendina.
     * @return stringa nel formato "codice - nome (edificio, P.piano, cap. capienza)"
     */
    @Override
    public String toString() {
        return codice + " - " + nome + " (" + edificio + ", P." + piano + ", cap. " + capienza + ")";
    }
}
