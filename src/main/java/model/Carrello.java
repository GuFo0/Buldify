package model;

// Carrello.java
public class Carrello 
{
    private int id;
    private int clienteId;
    private java.sql.Timestamp dataCreazione;
    private java.sql.Timestamp dataModifica;
    
    public Carrello() {}
    
    public Carrello(int clienteId) {
        this.clienteId = clienteId;
        this.dataCreazione = new java.sql.Timestamp(System.currentTimeMillis());
        this.dataModifica = this.dataCreazione;
    }
    
    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }
    
    public java.sql.Timestamp getDataCreazione() { return dataCreazione; }
    public void setDataCreazione(java.sql.Timestamp dataCreazione) { this.dataCreazione = dataCreazione; }
    
    public java.sql.Timestamp getDataModifica() { return dataModifica; }
    public void setDataModifica(java.sql.Timestamp dataModifica) { this.dataModifica = dataModifica; }
}