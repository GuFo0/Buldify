package model;

// CasePC.java
public class CasePC extends Prodotto 
{
    private String formato;
    private String materiale;
    private boolean finestraLaterale;
    private int numeroVentole;
    
    public CasePC() {}
    
    public CasePC(String nome, String descrizione, double prezzo, String marca, 
                  int quantitaDisponibile, String immagine, String formato, 
                  String materiale, boolean finestraLaterale, int numeroVentole) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibili, immagine);
        this.formato = formato;
        this.materiale = materiale;
        this.finestraLaterale = finestraLaterale;
        this.numeroVentole = numeroVentole;
    }
    
    @Override
    public String getTipo() { return "CasePC"; }
    
    // Getters e Setters specifici
    public String getFormato() { return formato; }
    public void setFormato(String formato) { this.formato = formato; }
    
    public String getMateriale() { return materiale; }
    public void setMateriale(String materiale) { this.materiale = materiale; }
    
    public boolean isFinestraLaterale() { return finestraLaterale; }
    public void setFinestraLaterale(boolean finestraLaterale) { this.finestraLaterale = finestraLaterale; }
    
    public int getNumeroVentole() { return numeroVentole; }
    public void setNumeroVentole(int numeroVentole) { this.numeroVentole = numeroVentole; }
}