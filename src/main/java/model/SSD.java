package model;

public class SSD extends Archiviazione {
    private String tipoSSD;

    public SSD() {
        super();
    }
    public SSD(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
               int capacitaGB, int velocitaMbs, String tipoSSD) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, capacitaGB, velocitaMbs, TipoArchiviaizone.SSD);
        this.tipoSSD = tipoSSD;
    }

    public String getTipoSSD() {
        return tipoSSD;
    }

    public void setTipoSSD(String tipoSSD) {
        this.tipoSSD = tipoSSD;
    }
}
