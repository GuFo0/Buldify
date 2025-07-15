package model;

// SSD.java
public class SSD extends Prodotto {
    private int capacita;
    private String interfaccia;
    private String formFactor;
    private int velocitaLettura;
    private int velocitaScrittura;
    
    public SSD() {}
    
    public SSD(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, String interfaccia, 
               String formFactor, int velocitaLettura, int velocitaScrittura) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.interfaccia = interfaccia;
        this.formFactor = formFactor;
        this.velocitaLettura = velocitaLettura;
        this.velocitaScrittura = velocitaScrittura;
    }
    
    @Override
    public String getTipo() { return "SSD"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public String getInterfaccia() { return interfaccia; }
    public void setInterfaccia(String interfaccia) { this.interfaccia = interfaccia; }
    
    public String getFormFactor() { return formFactor; }
    public void setFormFactor(String formFactor) { this.formFactor = formFactor; }
    
    public int getVelocitaLettura() { return velocitaLettura; }
    public void setVelocitaLettura(int velocitaLettura) { this.velocitaLettura = velocitaLettura; }
    
    public int getVelocitaScrittura() { return velocitaScrittura; }
    public void setVelocitaScrittura(int velocitaScrittura) { this.velocitaScrittura = velocitaScrittura; }
}