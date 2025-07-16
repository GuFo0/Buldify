package model;
/*TODO CRUD NON COMPLETO*/

public class Mouse extends Periferica {
    private int tasti;
    private int dpi;

    public Mouse(){
        super();
    }
    public Mouse(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
                 int tasti, int dpi) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaPeriferica.Mouse);
        this.tasti = tasti;
        this.dpi = dpi;
    }

    public int getTasti() {
        return tasti;
    }

    public void setTasti(int tasti) {
        this.tasti = tasti;
    }

    public int getDpi() {
        return dpi;
    }

    public void setDpi(int dpi) {
        this.dpi = dpi;
    }
}
