package model.bean;

public class Mouse {

    private int MouseID;
    private int Tasti;
    private int DPI;

    public Mouse() {
    }

    public Mouse(int MouseID, int Tasti, int DPI) {
        this.MouseID = MouseID;
        this.Tasti = Tasti;
        this.DPI = DPI;
    }

    public int getMouseID() {
        return MouseID;
    }

    public void setMouseID(int MouseID) {
        this.MouseID = MouseID;
    }

    public int getTasti() {
        return Tasti;
    }

    public void setTasti(int Tasti) {
        this.Tasti = Tasti;
    }

    public int getDPI() {
        return DPI;
    }

    public void setDPI(int DPI) {
        this.DPI = DPI;
    }

}
