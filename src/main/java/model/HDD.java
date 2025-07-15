package model;// HDD.java

public class HDD extends Prodotto {
    private int capacita;
    private int rpm;
    private int cache;
    private String interfaccia;
    
    public HDD() {}
    
    public HDD(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int capacita, int rpm, 
               int cache, String interfaccia) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.capacita = capacita;
        this.rpm = rpm;
        this.cache = cache;
        this.interfaccia = interfaccia;
    }
    
    @Override
    public String getTipo() { return "HDD"; }
    
    // Getters e Setters specifici
    public int getCapacita() { return capacita; }
    public void setCapacita(int capacita) { this.capacita = capacita; }
    
    public int getRpm() { return rpm; }
    public void setRpm(int rpm) { this.rpm = rpm; }
    
    public int getCache() { return cache; }
    public void setCache(int cache) { this.cache = cache; }
    
    public String getInterfaccia() { return interfaccia; }
    public void setInterfaccia(String interfaccia) { this.interfaccia = interfaccia; }
}