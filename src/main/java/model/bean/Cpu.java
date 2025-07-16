package model.bean;

public class Cpu {

    private int CpuID;
    private String Chipset;
    private float FrequenzaGHz;
    private int Core;
    private String Socket;
    private int Cache;

    public Cpu() {
    }

    public Cpu(int CpuID, String Chipset, float FrequenzaGHz, int Core, String Socket, int Cache) {
        this.CpuID = CpuID;
        this.Chipset = Chipset;
        this.FrequenzaGHz = FrequenzaGHz;
        this.Core = Core;
        this.Socket = Socket;
        this.Cache = Cache;
    }

    public int getCpuID() {
        return CpuID;
    }

    public void setCpuID(int CpuID) {
        this.CpuID = CpuID;
    }

    public String getChipset() {
        return Chipset;
    }

    public void setChipset(String Chipset) {
        this.Chipset = Chipset;
    }

    public float getFrequenzaGHz() {
        return FrequenzaGHz;
    }

    public void setFrequenzaGHz(float FrequenzaGHz) {
        this.FrequenzaGHz = FrequenzaGHz;
    }

    public int getCore() {
        return Core;
    }

    public void setCore(int Core) {
        this.Core = Core;
    }

    public String getSocket() {
        return Socket;
    }

    public void setSocket(String Socket) {
        this.Socket = Socket;
    }

    public int getCache() {
        return Cache;
    }

    public void setCache(int Cache) {
        this.Cache = Cache;
    }

}
