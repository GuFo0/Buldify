package model;// Mouse.java

public class Mouse extends Periferica {
    private int dpi;
    private int numeroPulsanti;
    private boolean gaming;
    
    public Mouse() {}
    
    public Mouse(String nome, String descrizione, double prezzo, String marca, 
                 int quantitaDisponibile, String immagine, String connettivita, 
                 int dpi, int numeroPulsanti, boolean gaming) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine, connettivita);
        this.dpi = dpi;
        this.numeroPulsanti = numeroPulsanti;
        this.gaming = gaming;
    }
    
    @Override
    public String getTipo() { return "Mouse"; }
    
    // Getters e Setters specifici
    public int getDpi() { return dpi; }
    public void setDpi(int dpi) { this.dpi = dpi; }
    
    public int getNumeroPulsanti() { return numeroPulsanti; }
    public void setNumeroPulsanti(int numeroPulsanti) { this.numeroPulsanti = numeroPulsanti; }
    
    public boolean isGaming() { return gaming; }
    public void setGaming(boolean gaming) { this.gaming = gaming; }
}