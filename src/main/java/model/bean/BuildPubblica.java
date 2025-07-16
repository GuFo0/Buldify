package model.bean;

public class BuildPubblica {

    private int BuildPubblicaID;
    private double Sconto;

    public BuildPubblica() {
    }

    public BuildPubblica(int BuildPubblicaID, double Sconto) {
        this.BuildPubblicaID = BuildPubblicaID;
        this.Sconto = Sconto;
    }

    public int getBuildPubblicaID() {
        return BuildPubblicaID;
    }

    public void setBuildPubblicaID(int BuildPubblicaID) {
        this.BuildPubblicaID = BuildPubblicaID;
    }

    public double getSconto() {
        return Sconto;
    }

    public void setSconto(double Sconto) {
        this.Sconto = Sconto;
    }

}
