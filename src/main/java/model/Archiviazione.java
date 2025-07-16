package model;

public class Archiviazione extends Hardware {
    public enum TipoArchiviaizone { HDD, SSD }

    private int capacitaGB;
    private int velocitaMbs;
    private TipoArchiviaizone tipo;

    public Archiviazione(){
        super();
    }
    public Archiviazione(String nome, String descrizione, double prezzo, String marca, int quantita, String immagine, Double sconto,
                         int capacitaGB, int velocitaMbs, TipoArchiviaizone tipo) {
        super(nome, descrizione, prezzo, marca, quantita, immagine, sconto, CategoriaHardware.Archiviazione);
        this.capacitaGB = capacitaGB;
        this.velocitaMbs = velocitaMbs;
        this.tipo = tipo;
    }

    public int getCapacitaGB() {
        return capacitaGB;
    }

    public void setCapacitaGB(int capacitaGB) {
        this.capacitaGB = capacitaGB;
    }

    public int getVelocitaMbs() {
        return velocitaMbs;
    }

    public void setVelocitaMbs(int velocitaMbs) {
        this.velocitaMbs = velocitaMbs;
    }

    public TipoArchiviaizone getTipo() {
        return tipo;
    }

    public void setTipo(TipoArchiviaizone tipo) {
        this.tipo = tipo;
    }
}
