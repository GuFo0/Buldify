package model.bean;

import java.util.ArrayList;
import java.util.List;

public class Build {
    private int buildID;
    private String nome;

    // Required component foreign keys
    private int cpuID;
    private int gpuID;
    private int ramID;
    private int psuID;
    private int schedaMadreID;
    private int casePcID;
    private int archiviazioneID;

    // Optional component foreign keys (nullable)
    private Integer cuffieID;
    private Integer monitorID;
    private Integer mouseID;
    private Integer tastieraID;

    private double totalPrice; // Prezzo lordo dalla colonna del DB
    private Double discountedPrice; // Prezzo scontato, può essere null se non c'è sconto


    public Build() {
        // Empty constructor
    }

    // Full constructor (useful for creation)
    public Build(String nome, int cpuID, int gpuID, int ramID, int psuID, int schedaMadreID, int casePcID, int archiviazioneID, Integer cuffieID, Integer monitorID, Integer mouseID, Integer tastieraID) {
        this.nome = nome;
        this.cpuID = cpuID;
        this.gpuID = gpuID;
        this.ramID = ramID;
        this.psuID = psuID;
        this.schedaMadreID = schedaMadreID;
        this.casePcID = casePcID;
        this.archiviazioneID = archiviazioneID;
        this.cuffieID = cuffieID;
        this.monitorID = monitorID;
        this.mouseID = mouseID;
        this.tastieraID = tastieraID;
    }


    // --- Getters and Setters ---

    public int getBuildID() {
        return buildID;
    }

    public void setBuildID(int buildID) {
        this.buildID = buildID;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCpuID() {
        return cpuID;
    }

    public void setCpuID(int cpuID) {
        this.cpuID = cpuID;
    }

    public int getGpuID() {
        return gpuID;
    }

    public void setGpuID(int gpuID) {
        this.gpuID = gpuID;
    }

    public int getRamID() {
        return ramID;
    }

    public void setRamID(int ramID) {
        this.ramID = ramID;
    }

    public int getPsuID() {
        return psuID;
    }

    public void setPsuID(int psuID) {
        this.psuID = psuID;
    }

    public int getSchedaMadreID() {
        return schedaMadreID;
    }

    public void setSchedaMadreID(int schedaMadreID) {
        this.schedaMadreID = schedaMadreID;
    }

    public int getCasePcID() {
        return casePcID;
    }

    public void setCasePcID(int casePcID) {
        this.casePcID = casePcID;
    }

    public int getArchiviazioneID() {
        return archiviazioneID;
    }

    public void setArchiviazioneID(int archiviazioneID) {
        this.archiviazioneID = archiviazioneID;
    }

    public Integer getCuffieID() {
        return cuffieID;
    }

    public void setCuffieID(Integer cuffieID) {
        this.cuffieID = cuffieID;
    }

    public Integer getMonitorID() {
        return monitorID;
    }

    public void setMonitorID(Integer monitorID) {
        this.monitorID = monitorID;
    }

    public Integer getMouseID() {
        return mouseID;
    }

    public void setMouseID(Integer mouseID) {
        this.mouseID = mouseID;
    }

    public Integer getTastieraID() {
        return tastieraID;
    }

    public void setTastieraID(Integer tastieraID) {
        this.tastieraID = tastieraID;
    }


    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(Double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    public List<Integer> getComponentIds() {
        List<Integer> ids = new ArrayList<>();
        ids.add(cpuID);
        ids.add(gpuID);
        ids.add(ramID);
        ids.add(psuID);
        ids.add(schedaMadreID);
        ids.add(casePcID);
        ids.add(archiviazioneID);
        if (cuffieID != null) ids.add(cuffieID);
        if (monitorID != null) ids.add(monitorID);
        if (mouseID != null) ids.add(mouseID);
        if (tastieraID != null) ids.add(tastieraID);
        return ids;
    }
}