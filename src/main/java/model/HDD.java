package model;

public class HDD extends Archiviazione {
    private int rpm;

    public HDD(){
        super();
    }
    public HDD(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, double sconto,
               int capacitaGB, int velocitaMbs, int rpm) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, capacitaGB, velocitaMbs, TipoArchiviaizone.HDD);
        this.rpm = rpm;
    }

    public int getRpm() {
        return rpm;
    }

    public void setRpm(int rpm) {
        this.rpm = rpm;
    }
}
