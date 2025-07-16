package model.bean;

public class Periferica {
    private int PerifericaID;
    private CategoriaPeriferica CategoriaPeriferica;
    public Periferica() {
    }

    public Periferica(int PerifericaID, CategoriaPeriferica CategoriaPeriferica) {
        this.PerifericaID = PerifericaID;
        this.CategoriaPeriferica = CategoriaPeriferica;
    }

    public int getPerifericaID() {
        return PerifericaID;
    }

    public void setPerifericaID(int PerifericaID) {
        this.PerifericaID = PerifericaID;
    }

    public CategoriaPeriferica getCategoriaPeriferica() {
        return CategoriaPeriferica;
    }

    public void setCategoriaPeriferica(CategoriaPeriferica CategoriaPeriferica) {
        this.CategoriaPeriferica = CategoriaPeriferica;
    }

    public enum CategoriaPeriferica {Mouse, Tastiera, Monitor, Cuffie}

}
