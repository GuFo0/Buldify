package model.bean;

public class Costruzione {

    private int BuildID;
    private int CpuID;
    private int GpuID;
    private int RamID;
    private int PsuID;
    private int SchedaMadreID;
    private int CasePcID;
    private int ArchiviazioneID;

    // --- CORRECTED: Changed optional FKs from int to Integer ---
    private Integer CuffieID;
    private Integer MonitorID;
    private Integer MouseID;
    private Integer TastieraID;

    public Costruzione() {
    }

    // Full constructor for only required fields
    public Costruzione(int buildID, int cpuID, int gpuID, int ramID, int psuID, int schedaMadreID, int casePcID, int archiviazioneID) {
        this.BuildID = buildID;
        this.CpuID = cpuID;
        this.GpuID = gpuID;
        this.RamID = ramID;
        this.PsuID = psuID;
        this.SchedaMadreID = schedaMadreID;
        this.CasePcID = casePcID;
        this.ArchiviazioneID = archiviazioneID;
    }

    // Getters and Setters
    public int getBuildID() {
        return BuildID;
    }

    public void setBuildID(int buildID) {
        BuildID = buildID;
    }

    public int getCpuID() {
        return CpuID;
    }

    public void setCpuID(int cpuID) {
        CpuID = cpuID;
    }

    public int getGpuID() {
        return GpuID;
    }

    public void setGpuID(int gpuID) {
        GpuID = gpuID;
    }

    public int getRamID() {
        return RamID;
    }

    public void setRamID(int ramID) {
        RamID = ramID;
    }

    public int getPsuID() {
        return PsuID;
    }

    public void setPsuID(int psuID) {
        PsuID = psuID;
    }

    public int getSchedaMadreID() {
        return SchedaMadreID;
    }

    public void setSchedaMadreID(int schedaMadreID) {
        SchedaMadreID = schedaMadreID;
    }

    public int getCasePcID() {
        return CasePcID;
    }

    public void setCasePcID(int casePcID) {
        CasePcID = casePcID;
    }

    public int getArchiviazioneID() {
        return ArchiviazioneID;
    }

    public void setArchiviazioneID(int archiviazioneID) {
        ArchiviazioneID = archiviazioneID;
    }

    // --- Corrected Getters/Setters for Integer ---
    public Integer getCuffieID() {
        return CuffieID;
    }

    public void setCuffieID(Integer cuffieID) {
        CuffieID = cuffieID;
    }

    public Integer getMonitorID() {
        return MonitorID;
    }

    public void setMonitorID(Integer monitorID) {
        MonitorID = monitorID;
    }

    public Integer getMouseID() {
        return MouseID;
    }

    public void setMouseID(Integer mouseID) {
        MouseID = mouseID;
    }

    public Integer getTastieraID() {
        return TastieraID;
    }

    public void setTastieraID(Integer tastieraID) {
        TastieraID = tastieraID;
    }
}