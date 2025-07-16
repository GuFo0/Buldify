package model.bean;

public class Cuffie {

    private int CuffieID;
    private String Tipo;

    public Cuffie() {
    }

    public Cuffie(int CuffieID, String Tipo) {
        this.CuffieID = CuffieID;
        this.Tipo = Tipo;
    }

    public int getCuffieID() {
        return CuffieID;
    }

    public void setCuffieID(int CuffieID) {
        this.CuffieID = CuffieID;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

}
