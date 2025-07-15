package model;

// Cuffie.java
public class Cuffie extends Periferica 
{
    private String tipoCuffie;
    private boolean microfono;
    private int impedenza;
    private String driver;
    
    public Cuffie() {}
    
    public Cuffie(String nome, String descrizione, double prezzo, String marca, 
                  int quantitaDisponibile, String immagine, String connettivita, 
                  String tipoCuffie, boolean microfono, int impedenza, String driver) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.tipoCuffie = tipoCuffie;
        this.microfono = microfono;
        this.impedenza = impedenza;
        this.driver = driver;
    }
    
    @Override
    public String getTipo() { return "Cuffie"; }
    
    // Getters e Setters specifici
    public String getTipoCuffie() { return tipoCuffie; }
    public void setTipoCuffie(String tipoCuffie) { this.tipoCuffie = tipoCuffie; }
    
    public boolean isMicrofono() { return microfono; }
    public void setMicrofono(boolean microfono) { this.microfono = microfono; }
    
    public int getImpedenza() { return impedenza; }
    public void setImpedenza(int impedenza) { this.impedenza = impedenza; }
    
    public String getDriver() { return driver; }
    public void setDriver(String driver) { this.driver = driver; }
}