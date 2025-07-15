package model;// PSU.java (Alimentatore)

public class PSU extends Prodotto {
    private int potenza;
    private String certificazione;
    private boolean modulare;
    
    public PSU() {}
    
    public PSU(String nome, String descrizione, double prezzo, String marca, 
               int quantitaDisponibile, String immagine, int potenza, 
               String certificazione, boolean modulare) {
        super(nome, descrizione, prezzo, marca, quantitaDisponibile, immagine);
        this.potenza = potenza;
        this.certificazione = certificazione;
        this.modulare = modulare;
    }
    
    @Override
    public String getTipo() { return "PSU"; }
    
    // Getters e Setters specifici
    public int getPotenza() { return potenza; }
    public void setPotenza(int potenza) { this.potenza = potenza; }
    
    public String getCertificazione() { return certificazione; }
    public void setCertificazione(String certificazione) { this.certificazione = certificazione; }
    
    public boolean isModulare() { return modulare; }
    public void setModulare(boolean modulare) { this.modulare = modulare; }
}