package model;

public class Cuffie extends Periferica {
    private String tipo;

    public Cuffie(){
        super();
    }
    public Cuffie(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
                  String tipo) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaPeriferica.Cuffie);
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
