package model.bean;

public class Hardware {
    private int HardwareID;

    ;
    private CategoriaHardware CategoriaHardware;
    public Hardware() {
    }

    public Hardware(int HardwareID, CategoriaHardware CategoriaHardware) {
        this.HardwareID = HardwareID;
        this.CategoriaHardware = CategoriaHardware;
    }

    public int getHardwareID() {
        return HardwareID;
    }

    public void setHardwareID(int HardwareID) {
        this.HardwareID = HardwareID;
    }

    public CategoriaHardware getCategoriaHardware() {
        return CategoriaHardware;
    }

    public void setCategoriaHardware(CategoriaHardware CategoriaHardware) {
        this.CategoriaHardware = CategoriaHardware;
    }

    public enum CategoriaHardware {CPU, GPU, RAM, PSU, SchedaMadre, CasePC, Archiviazione}

}
