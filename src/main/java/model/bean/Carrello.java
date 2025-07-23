package model.bean;

public class Carrello {
    private int clienteID;
    private int prodottoID;
    private int quantita;

    // NUOVO CAMPO: Può essere null se il prodotto non fa parte di una build
    private Integer buildID;

    // --- Costruttori ---
    public Carrello() {
    }

    // --- Getters e Setters ---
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