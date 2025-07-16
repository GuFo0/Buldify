package model.bean;

public class Acquisto {

    private int OrdineID;
    private int ProdottoID;
    private int Quantita;
    private double PrezzoSingolo;

    public Acquisto() {
    }

    public Acquisto(int Quantita, double PrezzoSingolo) {
        this.Quantita = Quantita;
        this.PrezzoSingolo = PrezzoSingolo;
    }

    public int getOrdineID() {
        return OrdineID;
    }

    public void setOrdineID(int OrdineID) {
        this.OrdineID = OrdineID;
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

    public double getPrezzoSingolo() {
        return PrezzoSingolo;
    }

    public void setPrezzoSingolo(double PrezzoSingolo) {
        this.PrezzoSingolo = PrezzoSingolo;
    }

}
