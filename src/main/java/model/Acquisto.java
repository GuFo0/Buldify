package model;

// Acquisto.java (Dettaglio prodotti nell'ordine)
public class Acquisto {
    private int id;
    private int ordineId;
    private int prodottoId;
    private String tipoProdotto;
    private int quantita;
    private double prezzoUnitario;
    
    public Acquisto() {}
    
    public Acquisto(int ordineId, int prodottoId, String tipoProdotto, int quantita, double prezzoUnitario) {
        this.ordineId = ordineId;
        this.prodottoId = prodottoId;
        this.tipoProdotto = tipoProdotto;
        this.quantita = quantita;
        this.prezzoUnitario = prezzoUnitario;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getOrdineId() { return ordineId; }
    public void setOrdineId(int ordineId) { this.ordineId = ordineId; }
    
    public int getProdottoId() { return prodottoId; }
    public void setProdottoId(int prodottoId) { this.prodottoId = prodottoId; }
    
    public String getTipoProdotto() { return tipoProdotto; }
    public void setTipoProdotto(String tipoProdotto) { this.tipoProdotto = tipoProdotto; }
    
    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }
    
    public double getPrezzoUnitario() { return prezzoUnitario; }
    public void setPrezzoUnitario(double prezzoUnitario) { this.prezzoUnitario = prezzoUnitario; }
    
    public double getSubtotale() {
        return quantita * prezzoUnitario;
    }
}