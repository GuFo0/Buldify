package model.bean;

public class Carrello {
    private int carrelloItemID; // Chiave primaria della tabella
    private int clienteID;
    private int prodottoID;
    private int quantita;
    private Integer buildID; // Integer per gestire i valori NULL

    // Costruttori
    public Carrello() {}

    // Getters e Setters
    public int getCarrelloItemID() {
        return carrelloItemID;
    }

    public void setCarrelloItemID(int carrelloItemID) {
        this.carrelloItemID = carrelloItemID;
    }

    public int getClienteID() {
        return clienteID;
    }

    public void setClienteID(int clienteID) {
        this.clienteID = clienteID;
    }

    public int getProdottoID() {
        return prodottoID;
    }

    public void setProdottoID(int prodottoID) {
        this.prodottoID = prodottoID;
    }

    public int getQuantita() {
        return quantita;
    }

    public void setQuantita(int quantita) {
        this.quantita = quantita;
    }

    public Integer getBuildID() {
        return buildID;
    }

    public void setBuildID(Integer buildID) {
        this.buildID = buildID;
    }
}