package model.bean;

public class Hdd {

    private int HddID;
    private int Rpm;

    public Hdd() {
    }

    public Hdd(int HddID, int Rpm) {
        this.HddID = HddID;
        this.Rpm = Rpm;
    }

    public int getHddID() {
        return HddID;
    }

    public void setHddID(int HddID) {
        this.HddID = HddID;
    }

    public int getRpm() {
        return Rpm;
    }

    public void setRpm(int Rpm) {
        this.Rpm = Rpm;
    }

}
