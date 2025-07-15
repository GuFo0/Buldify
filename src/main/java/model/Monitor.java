package model;// Monitor.java

public class Monitor extends Periferica {
    private double dimensione;
    private String risoluzione;
    private int refreshRate;
    private String pannello;
    
    public Monitor() {}
    
    public Monitor(String nome, String descrizione, double prezzo, String marca, 
                   int quantitaDisponibile, String immagine, String connettivita, 
                   double dimensione, String risoluzione, int refreshRate, String pannello) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.dimensione = dimensione;
        this.risoluzione = risoluzione;
        this.refreshRate = refreshRate;
        this.pannello = pannello;
    }
    
    @Override
    public String getTipo() { return "Monitor"; }
    
    // Getters e Setters specifici
    public double getDimensione() { return dimensione; }
    public void setDimensione(double dimensione) { this.dimensione = dimensione; }
    
    public String getRisoluzione() { return risoluzione; }
    public void setRisoluzione(String risoluzione) { this.risoluzione = risoluzione; }
    
    public int getRefreshRate() { return refreshRate; }
    public void setRefreshRate(int refreshRate) { this.refreshRate = refreshRate; }
    
    public String getPannello() { return pannello; }
    public void setPannello(String pannello) { this.pannello = pannello; }
}