package model;// Ordine.java

public class Ordine {
    private int id;
    private int clienteId;
    private double totale;
    private String stato;
    private String metodoPagamento;
    private String indirizzoSpedizione;
    private java.sql.Timestamp dataOrdine;
    private java.sql.Timestamp dataSpedizione;
    
    public Ordine() {}
    
    public Ordine(int clienteId, double totale, String metodoPagamento, String indirizzoSpedizione) {
        this.clienteId = clienteId;
        this.totale = totale;
        this.metodoPagamento = metodoPagamento;
        this.indirizzoSpedizione = indirizzoSpedizione;
        this.stato = "In elaborazione";
        this.dataOrdine = new java.sql.Timestamp(System.currentTimeMillis());
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    
    public double getTotale() { return totale; }
    public void setTotale(double totale) { this.totale = totale; }
    
    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }
    
    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }
    
    public String getIndirizzoSpedizione() { return indirizzoSpedizione; }
    public void setIndirizzoSpedizione(String indirizzoSpedizione) { this.indirizzoSpedizione = indirizzoSpedizione; }
    
    public java.sql.Timestamp getDataOrdine() { return dataOrdine; }
    public void setDataOrdine(java.sql.Timestamp dataOrdine) { this.dataOrdine = dataOrdine; }
    
    public java.sql.Timestamp getDataSpedizione() { return dataSpedizione; }
    public void setDataSpedizione(java.sql.Timestamp dataSpedizione) { this.dataSpedizione = dataSpedizione; }
}