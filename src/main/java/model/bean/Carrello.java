package model.bean;

public class Carrello {

    private int ClienteID;
    private int ProdottoID;
    private int Quantita;

    public Carrello() {
    }

    public Carrello(int Quantita) {
        this.Quantita = Quantita;
    }

    public int getClienteID() {
        return ClienteID;
    }

    public void setClienteID(int ClienteID) {
        this.ClienteID = ClienteID;
    }

    public int getProdottoID() {
        return ProdottoID;
    }

    public void setProdottoID(int ProdottoID) {
        this.ProdottoID = ProdottoID;
    }

    public int getQuantita() {
        return Quantita;
    }

    public void setQuantita(int Quantita) {
        this.Quantita = Quantita;
    }

}
