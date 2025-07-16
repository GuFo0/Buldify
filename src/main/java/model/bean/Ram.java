package model.bean;

public class Ram {

    private int RamID;
    private String Tipo;
    private int DimensioneGB;
    private int FrequenzaMHz;

    public Ram() {
    }

    public Ram(int RamID, String Tipo, int DimensioneGB, int FrequenzaMHz) {
        this.RamID = RamID;
        this.Tipo = Tipo;
        this.DimensioneGB = DimensioneGB;
        this.FrequenzaMHz = FrequenzaMHz;
    }

    public int getRamID() {
        return RamID;
    }

    public void setRamID(int RamID) {
        this.RamID = RamID;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public int getDimensioneGB() {
        return DimensioneGB;
    }

    public void setDimensioneGB(int DimensioneGB) {
        this.DimensioneGB = DimensioneGB;
    }

    public int getFrequenzaMHz() {
        return FrequenzaMHz;
    }

    public void setFrequenzaMHz(int FrequenzaMHz) {
        this.FrequenzaMHz = FrequenzaMHz;
    }

}
