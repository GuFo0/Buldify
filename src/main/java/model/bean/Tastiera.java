package model.bean;

public class Tastiera {

    private int TastieraID;
    private String Taglia;
    private String Tipo;

    public Tastiera() {
    }

    public Tastiera(int TastieraID, String Taglia, String Tipo) {
        this.TastieraID = TastieraID;
        this.Taglia = Taglia;
        this.Tipo = Tipo;
    }

    public int getTastieraID() {
        return TastieraID;
    }

    public void setTastieraID(int TastieraID) {
        this.TastieraID = TastieraID;
    }

    public String getTaglia() {
        return Taglia;
    }

    public void setTaglia(String Taglia) {
        this.Taglia = Taglia;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

}
