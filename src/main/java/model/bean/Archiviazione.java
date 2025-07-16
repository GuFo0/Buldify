package model.bean;

public class Archiviazione {
    private int ArchiviazioneID;
    private int CapacitaGB;
    private int VelocitaMbs;
    private TipoArchiviazione Tipo;
    public Archiviazione() {
    }

    public Archiviazione(int ArchiviazioneID, int CapacitaGB, int VelocitaMbs, TipoArchiviazione Tipo) {
        this.ArchiviazioneID = ArchiviazioneID;
        this.CapacitaGB = CapacitaGB;
        this.VelocitaMbs = VelocitaMbs;
        this.Tipo = Tipo;
    }

    public int getArchiviazioneID() {
        return ArchiviazioneID;
    }

    public void setArchiviazioneID(int ArchiviazioneID) {
        this.ArchiviazioneID = ArchiviazioneID;
    }

    public int getCapacitaGB() {
        return CapacitaGB;
    }

    public void setCapacitaGB(int CapacitaGB) {
        this.CapacitaGB = CapacitaGB;
    }

    public int getVelocitaMbs() {
        return VelocitaMbs;
    }

    public void setVelocitaMbs(int VelocitaMbs) {
        this.VelocitaMbs = VelocitaMbs;
    }

    public TipoArchiviazione getTipo() {
        return Tipo;
    }

    public void setTipo(TipoArchiviazione Tipo) {
        this.Tipo = Tipo;
    }

    public enum TipoArchiviazione {HDD, SSD}

}
