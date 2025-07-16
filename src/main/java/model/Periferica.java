package model;

public class Periferica extends Prodotto {
    public enum CategoriaPeriferica { Mouse, Tastiera, Monitor, Cuffie }

    private CategoriaPeriferica categoriaPeriferica;

    public Periferica(){
        super();
    }
    public Periferica(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
                      CategoriaPeriferica categoriaPeriferica) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaProdotto.PERIFERICA);
        this.categoriaPeriferica = categoriaPeriferica;
    }

    public CategoriaPeriferica getCategoriaPeriferica() {
        return categoriaPeriferica;
    }

    public void setCategoriaPeriferica(CategoriaPeriferica categoriaPeriferica) {
        this.categoriaPeriferica = categoriaPeriferica;
    }
}
