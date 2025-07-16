package model.bean;

public class Gpu {

    private int GpuID;
    private int VramGB;
    private int NumeroCore;

    public Gpu() {
    }

    public Gpu(int GpuID, int VramGB, int NumeroCore) {
        this.GpuID = GpuID;
        this.VramGB = VramGB;
        this.NumeroCore = NumeroCore;
    }

    public int getGpuID() {
        return GpuID;
    }

    public void setGpuID(int GpuID) {
        this.GpuID = GpuID;
    }

    public int getVramGB() {
        return VramGB;
    }

    public void setVramGB(int VramGB) {
        this.VramGB = VramGB;
    }

    public int getNumeroCore() {
        return NumeroCore;
    }

    public void setNumeroCore(int NumeroCore) {
        this.NumeroCore = NumeroCore;
    }

}
