package model.bean;

public class CasePc {

    private int CasePcID;
    private String Formato;
    private boolean isRGB;

    public CasePc() {
    }

    public CasePc(int CasePcID, String Formato, boolean isRGB) {
        this.CasePcID = CasePcID;
        this.Formato = Formato;
        this.isRGB = isRGB;
    }

    public int getCasePcID() {
        return CasePcID;
    }

    public void setCasePcID(int CasePcID) {
        this.CasePcID = CasePcID;
    }

    public String getFormato() {
        return Formato;
    }

    public void setFormato(String Formato) {
        this.Formato = Formato;
    }

    public boolean isIsRGB() {
        return isRGB;
    }

    public void setIsRGB(boolean isRGB) {
        this.isRGB = isRGB;
    }

}
