package it.unisa.diem.ingegneriadelsoftware.model;

public class Docente {
    private String nome;
    private String cognome;
    private String email;
        
        public Docente(String nome, String cognome, String email){
            setNome("nome");
            setCognome("cognome");
            setEmail("email");
        }
        public String getNome(){
            return nome;
        }
        public String getCognome(){
            return cognome;
        }
        public String getEmail(){
            return email;
        }
        public void setNome(String nome){
            if(nome==null || nome.trim().isEmpty())
                throw new IllegalArgumentException("Erroe nell'inserimento del nome");
            this.nome=nome.trim();
        }
        public void setCognome(String cognome){
            if(cognome==null || cognome.trim().isEmpty())
                throw new IllegalArgumentException("Errore nell'inserimento del cognome");
            this.cognome=cognome.trim();  
        }
        public void setEmail(String email){
            if(email==null || email.trim().isEmpty())
                throw new IllegalArgumentException("Errore nell'inserimento dell'email");
            this.email=email.trim();
        }
}   

