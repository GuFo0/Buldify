package model;

public class CasePC extends Hardware {
    private String formato;
    private boolean isRGB;


    public CasePC(){
        super();
    }
    public CasePC(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
                  String formato, boolean isRGB) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.CasePC);
        this.formato = formato;
        this.isRGB = isRGB;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public boolean isRGB() {
        return isRGB;
    }

    public void setRGB(boolean RGB) {
        isRGB = RGB;
    }
}
