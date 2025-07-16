package model.bean;

import java.sql.Timestamp;

public class Ordine {
    public enum StatoOrdine{Elaborazione, Spedito, Consegnato, Annullato}

    private int OrdineID;
    private Timestamp DataOrdine;
    private double Totale;
    private StatoOrdine Stato;
    private int ClienteID;
    private String IndirizzoSpedizione;
    private String CAPSpedizione;

    public Ordine() {
    }

    public Ordine(Timestamp DataOrdine, double Totale, StatoOrdine Stato, String IndirizzoSpedizione, String CAPSpedizione) {
        this.DataOrdine = DataOrdine;
        this.Totale = Totale;
        this.Stato = Stato;
        this.IndirizzoSpedizione = IndirizzoSpedizione;
        this.CAPSpedizione = CAPSpedizione;
    }

    public int getOrdineID() {
        return OrdineID;
    }

    public void setOrdineID(int OrdineID) {
        this.OrdineID = OrdineID;
    }

    public Timestamp getDataOrdine() {
        return DataOrdine;
    }

    public void setDataOrdine(Timestamp DataOrdine) {
        this.DataOrdine = DataOrdine;
    }

    public double getTotale() {
        return Totale;
    }

    public void setTotale(double Totale) {
        this.Totale = Totale;
    }

    public StatoOrdine getStato() {
        return Stato;
    }

    public void setStato(StatoOrdine Stato) {
        this.Stato = Stato;
    }

    public int getClienteID() {
        return ClienteID;
    }

    public void setClienteID(int ClienteID) {
        this.ClienteID = ClienteID;
    }

    public String getIndirizzoSpedizione() {
        return IndirizzoSpedizione;
    }

    public void setIndirizzoSpedizione(String IndirizzoSpedizione) {
        this.IndirizzoSpedizione = IndirizzoSpedizione;
    }

    public String getCAPSpedizione() {
        return CAPSpedizione;
    }

    public void setCAPSpedizione(String CAPSpedizione) {
        this.CAPSpedizione = CAPSpedizione;
    }

}
