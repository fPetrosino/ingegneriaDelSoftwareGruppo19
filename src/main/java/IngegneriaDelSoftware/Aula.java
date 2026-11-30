package IngegneriaDelSoftware;

public class Aula {
        private String codiceIdentificativo;
        private String nome;
        private int capienza;
        private String edificio;
        private int piano;
            
            public Aula(String codiceIdentificativo, String nome, int capienza, String edificio, int piano){
                setCodiceIdentificativo(codiceIdentificativo);
                setNome(nome);
                setCapienza(capienza);
                setEdificio(edificio);
                setPiano(piano);
            }
            public String getCodiceIdentificativo(){
                return codiceIdentificativo;
            }
            public String getNome(){
                return nome;
            }
            public int getCapienza(){
                return capienza;
            }
            public String getEdificio(){
                return edificio;
            }
            public int getPiano(){
                return piano;
            }
            public void setCodiceIdentificativo(String codiceIdentificativo){
                if(codiceIdentificativo==null || codiceIdentificativo.trim().isEmpty())
                        throw new IllegalArgumentException("Errore nell'inserimento del codice");
                this.codiceIdentificativo=codiceIdentificativo.trim();
            }
            public void setNome(String nome){
                if(nome==null || nome.trim().isEmpty())
                    throw new IllegalArgumentException("Errore nell'inserimento dell'aula");
                this.nome=nome.trim();
            }
            public void setCapienza(int capienza){
                if(capienza<=0)
                    throw new IllegalArgumentException("Errore nell'inserimento della capienza");
                this.capienza=capienza;
            }
            public void setEdificio(String edificio){
                if(edificio==null || edificio.trim().isEmpty())
                    throw new IllegalArgumentException("Errore nell'inserimento dell'edificio");
                this.edificio=edificio.trim();
            }
            public void setPiano(int piano){
                this.piano=piano;
            }
}   

