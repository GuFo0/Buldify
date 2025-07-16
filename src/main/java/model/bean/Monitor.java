package model.bean;

public class Monitor {

    private int MonitorID;
    private int FrequenzaHz;
    private String Risoluzione;
    private float DimensioneInch;

    public Monitor() {
    }

    public Monitor(int MonitorID, int FrequenzaHz, String Risoluzione, float DimensioneInch) {
        this.MonitorID = MonitorID;
        this.FrequenzaHz = FrequenzaHz;
        this.Risoluzione = Risoluzione;
        this.DimensioneInch = DimensioneInch;
    }

    public int getMonitorID() {
        return MonitorID;
    }

    public void setMonitorID(int MonitorID) {
        this.MonitorID = MonitorID;
    }

    public int getFrequenzaHz() {
        return FrequenzaHz;
    }

    public void setFrequenzaHz(int FrequenzaHz) {
        this.FrequenzaHz = FrequenzaHz;
    }

    public String getRisoluzione() {
        return Risoluzione;
    }

    public void setRisoluzione(String Risoluzione) {
        this.Risoluzione = Risoluzione;
    }

    public float getDimensioneInch() {
        return DimensioneInch;
    }

    public void setDimensioneInch(float DimensioneInch) {
        this.DimensioneInch = DimensioneInch;
    }

}
