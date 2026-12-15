package it.unisa.diem.ingegneriadelsoftware.model;

import java.util.Objects;

/**
 * @brief Rappresenta un docente, identificato dalla sua e-mail istituzionale.
 *
 * I docenti si ordinano per cognome e poi per nome.
 */
public class Docente implements Comparable<Docente> {
    private final String email;
    private String nome;
    private String cognome;

    /**
     * @brief Crea un nuovo docente.
     * @param email e-mail istituzionale (univoca)
     * @param nome nome del docente
     * @param cognome cognome del docente
     */
    public Docente(String email, String nome, String cognome) {
        this.email = email;
        this.nome = nome;
        this.cognome = cognome;
    }

    /**
     * @brief Restituisce l'e-mail istituzionale del docente.
     * @return e-mail del docente
     */
    public String getEmail() { return email; }
    /**
     * @brief Restituisce il nome del docente.
     * @return nome
     */
    public String getNome() { return nome; }
    /**
     * @brief Cambia il nome del docente.
     * @param nome nuovo nome
     */
    public void setNome(String nome) { this.nome = nome; }
    /**
     * @brief Restituisce il cognome del docente.
     * @return cognome
     */
    public String getCognome() { return cognome; }
    /**
     * @brief Cambia il cognome del docente.
     * @param cognome nuovo cognome
     */
    public void setCognome(String cognome) { this.cognome = cognome; }

    /**
     * @brief Confronta due docenti per cognome, poi per nome e infine per e-mail.
     *
     * Il confronto non distingue maiuscole e minuscole. Viene usato per ordinare l'elenco dei docenti.
     * @param other docente da confrontare
     * @return valore negativo, zero o positivo se questo docente viene prima, è uguale o viene dopo
     */
    @Override
    public int compareTo(Docente other) {
        int cmpCognome = vuotaSeNull(this.cognome).compareToIgnoreCase(vuotaSeNull(other.cognome));
        if (cmpCognome != 0) return cmpCognome;
        int cmpNome = vuotaSeNull(this.nome).compareToIgnoreCase(vuotaSeNull(other.nome));
        if (cmpNome != 0) return cmpNome;
        return vuotaSeNull(this.email).compareToIgnoreCase(vuotaSeNull(other.email));
    }

    private String vuotaSeNull(String testo) {
        return testo == null ? "" : testo;
    }

    /**
     * @brief Due docenti sono uguali se hanno la stessa e-mail (senza distinguere maiuscole e minuscole).
     * @param o oggetto da confrontare
     * @return true se o è un docente con la stessa e-mail
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Docente)) return false;
        Docente docente = (Docente) o;
        return email != null && email.equalsIgnoreCase(docente.email);
    }

    /**
     * @brief Calcola l'hash a partire dall'e-mail in minuscolo, in modo coerente con equals().
     * @return hash del docente
     */
    @Override
    public int hashCode() {
        return Objects.hash(email == null ? null : email.toLowerCase());
    }

    /**
     * @brief Restituisce il docente in forma leggibile.
     * @return stringa nel formato "cognome nome <email>"
     */
    @Override
    public String toString() {
        return cognome + " " + nome + " <" + email + ">";
    }
}
