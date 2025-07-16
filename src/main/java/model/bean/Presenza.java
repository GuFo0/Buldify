package model.bean;

public class Presenza {

    private int CarrelloID;
    private int ProdottoID;
    private int Quantita;

    public Presenza() {
    }

    public Presenza(int Quantita) {
        this.Quantita = Quantita;
    }

    public int getCarrelloID() {
        return CarrelloID;
    }

    public void setCarrelloID(int CarrelloID) {
        this.CarrelloID = CarrelloID;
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
