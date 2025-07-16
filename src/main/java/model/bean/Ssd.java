package model.bean;

public class Ssd {

    private int SsdID;
    private String Tipo;

    public Ssd() {
    }

    public Ssd(int SsdID, String Tipo) {
        this.SsdID = SsdID;
        this.Tipo = Tipo;
    }

    public int getSsdID() {
        return SsdID;
    }

    public void setSsdID(int SsdID) {
        this.SsdID = SsdID;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

}
