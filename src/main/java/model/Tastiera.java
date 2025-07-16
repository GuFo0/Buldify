package model;

public class Tastiera extends Periferica {
    private String taglia;
    private String tipo;

    public Tastiera(){
        super();
    }
    public Tastiera(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
                    String taglia, String tipo) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaPeriferica.Tastiera);
        this.taglia = taglia;
        this.tipo = tipo;
    }

    public String getTaglia() {
        return taglia;
    }

    public void setTaglia(String taglia) {
        this.taglia = taglia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
