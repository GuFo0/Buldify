package model.bean;

public class BuildPrivata {

    private int BuildPrivataID;
    private int ClienteID;

    public BuildPrivata() {
    }

    public BuildPrivata(int BuildPrivataID) {
        this.BuildPrivataID = BuildPrivataID;
    }

    public int getBuildPrivataID() {
        return BuildPrivataID;
    }

    public void setBuildPrivataID(int BuildPrivataID) {
        this.BuildPrivataID = BuildPrivataID;
    }

    public int getClienteID() {
        return ClienteID;
    }

    public void setClienteID(int ClienteID) {
        this.ClienteID = ClienteID;
    }

}
