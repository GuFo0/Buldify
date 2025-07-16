package model.bean;

public class Build {

    private int BuildID;
    private String Nome;

    public Build() {
    }

    public Build(String Nome) {
        this.Nome = Nome;
    }

    public int getBuildID() {
        return BuildID;
    }

    public void setBuildID(int BuildID) {
        this.BuildID = BuildID;
    }

    public String getNome() {
        return Nome;
    }

    public void setNome(String Nome) {
        this.Nome = Nome;
    }

}
