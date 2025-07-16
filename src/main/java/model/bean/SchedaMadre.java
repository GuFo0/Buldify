package model.bean;

public class SchedaMadre {

    private int SchedaMadreID;
    private String Socket;
    private String Formato;

    public SchedaMadre() {
    }

    public SchedaMadre(int SchedaMadreID, String Socket, String Formato) {
        this.SchedaMadreID = SchedaMadreID;
        this.Socket = Socket;
        this.Formato = Formato;
    }

    public int getSchedaMadreID() {
        return SchedaMadreID;
    }

    public void setSchedaMadreID(int SchedaMadreID) {
        this.SchedaMadreID = SchedaMadreID;
    }

    public String getSocket() {
        return Socket;
    }

    public void setSocket(String Socket) {
        this.Socket = Socket;
    }

    public String getFormato() {
        return Formato;
    }

    public void setFormato(String Formato) {
        this.Formato = Formato;
    }

}
