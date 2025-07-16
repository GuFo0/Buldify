package model.bean;

public class Prodotto {
    private int ProdottoID;

    ;
    private String Nome;
    private String Descrizione;
    private double Prezzo;
    private String Marca;
    private int Quantita;
    private double Sconto;
    private String ImmaginePath;
    private CategoriaProdotto CategoriaProdotto;
    public Prodotto() {
    }

    public Prodotto(String Nome, String Descrizione, double Prezzo, String Marca, int Quantita, double Sconto, String ImmaginePath, CategoriaProdotto CategoriaProdotto) {
        this.Nome = Nome;
        this.Descrizione = Descrizione;
        this.Prezzo = Prezzo;
        this.Marca = Marca;
        this.Quantita = Quantita;
        this.Sconto = Sconto;
        this.ImmaginePath = ImmaginePath;
        this.CategoriaProdotto = CategoriaProdotto;
    }

    public int getProdottoID() {
        return ProdottoID;
    }

    public void setProdottoID(int ProdottoID) {
        this.ProdottoID = ProdottoID;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

    public String getDescrizione() {
        return Descrizione;
    }

    public void setDescrizione(String Descrizione) {
        this.Descrizione = Descrizione;
    }

    public double getPrezzo() {
        return Prezzo;
    }

    public void setPrezzo(double Prezzo) {
        this.Prezzo = Prezzo;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public int getQuantita() {
        return Quantita;
    }

    public void setQuantita(int Quantita) {
        this.Quantita = Quantita;
    }

    public double getSconto() {
        return Sconto;
    }

    public void setSconto(double Sconto) {
        this.Sconto = Sconto;
    }

    public String getImmaginePath() {
        return ImmaginePath;
    }

    public void setImmaginePath(String ImmaginePath) {
        this.ImmaginePath = ImmaginePath;
    }

    public CategoriaProdotto getCategoriaProdotto() {
        return CategoriaProdotto;
    }

    public void setCategoriaProdotto(CategoriaProdotto CategoriaProdotto) {
        this.CategoriaProdotto = CategoriaProdotto;
    }

    public enum CategoriaProdotto {Hardware, Periferica}

}
