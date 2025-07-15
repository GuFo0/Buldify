package model;

// Presenza.java (Elemento del carrello)
public class Presenza {
    private int id;
    private int carrelloId;
    private int prodottoId;
    private int quantita;
    private String tipoProdotto;
    
    public Presenza() {}
    
    public Presenza(int carrelloId, int prodottoId, int quantita, String tipoProdotto) {
        this.carrelloId = carrelloId;
        this.prodottoId = prodottoId;
        this.quantita = quantita;
        this.tipoProdotto = tipoProdotto;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getCarrelloId() { return carrelloId; }
    public void setCarrelloId(int carrelloId) { this.carrelloId = carrelloId; }
    
    public int getProdottoId() { return prodottoId; }
    public void setProdottoId(int prodottoId) { this.prodottoId = prodottoId; }
    
    public int getQuantita() { return quantita; }
    public void setQuantita(int quantita) { this.quantita = quantita; }
    
    public String getTipoProdotto() { return tipoProdotto; }
    public void setTipoProdotto(String tipoProdotto) { this.tipoProdotto = tipoProdotto; }
}