package model.dao;

import model.bean.Cpu;
import model.bean.Prodotto;
import model.bean.SchedaMadre;
import model.bean.ProdottoDettagliato;
import util.ConPool;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdottoDettagliatoDAO {

    private final ProdottoDAO prodottoDAO = new ProdottoDAO(); // Per riutilizzare l'extract base

    public List<ProdottoDettagliato> doRetrieveAllCPUsWithDetails() {
        List<ProdottoDettagliato> prodottiDettagliati = new ArrayList<>();
        // Query che unisce Prodotto e CPU
        String query = "SELECT p.*, c.Socket FROM Prodotto p JOIN CPU c ON p.ProdottoID = c.CpuID";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                // 1. Estrai il Prodotto base
                Prodotto p = prodottoDAO.extractFromResultSet(rs);
                // 2. Crea il DTO a partire dal Prodotto
                ProdottoDettagliato dto = new ProdottoDettagliato(p);
                // 3. Aggiungi i dettagli specifici della CPU
                dto.setSocket(rs.getString("Socket"));
                prodottiDettagliati.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prodottiDettagliati;
    }

    public List<ProdottoDettagliato> doRetrieveAllMotherboardsWithDetails() {
        List<ProdottoDettagliato> prodottiDettagliati = new ArrayList<>();
        // Query che unisce Prodotto e SchedaMadre
        String query = "SELECT p.*, sm.Socket, sm.Formato FROM Prodotto p JOIN SchedaMadre sm ON p.ProdottoID = sm.SchedaMadreID";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Prodotto p = prodottoDAO.extractFromResultSet(rs);
                ProdottoDettagliato dto = new ProdottoDettagliato(p);
                dto.setSocket(rs.getString("Socket"));
                dto.setFormato(rs.getString("Formato"));
                prodottiDettagliati.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prodottiDettagliati;
    }


     /**
     * Recupera tutte le schede madri compatibili con un dato socket.
     * @param socket Il socket della CPU (es. "AM5", "LGA1700").
     * @return Una lista di prodotti SchedaMadre.
     */

    public List<ProdottoDettagliato> doRetrieveMotherboardsBySocket(String socket) {
        List<ProdottoDettagliato> prodottiDettagliati = new ArrayList<>();

        // --- MODIFICA CHIAVE NELLA QUERY: Aggiungiamo sm.Formato alla SELECT ---
        String query = "SELECT p.*, sm.Socket, sm.Formato FROM Prodotto p JOIN SchedaMadre sm ON p.ProdottoID = sm.SchedaMadreID WHERE UPPER(TRIM(sm.Socket)) = UPPER(TRIM(?))";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, socket);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Prodotto p = prodottoDAO.extractFromResultSet(rs);
                ProdottoDettagliato dto = new ProdottoDettagliato(p);

                dto.setSocket(rs.getString("Socket"));
                // --- MODIFICA CHIAVE NEL CODICE: Leggiamo il formato e lo impostiamo nel DTO ---
                dto.setFormato(rs.getString("Formato"));

                prodottiDettagliati.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prodottiDettagliati;
    }

    /**
     * Recupera tutti i case compatibili con un dato formato di scheda madre.
     * @param formato Il formato della scheda madre (es. "ATX", "MICRO-ATX").
     * @return Una lista di prodotti CasePC.
     */
    public List<ProdottoDettagliato> doRetrieveCasesByFormato(String formato) {
        List<ProdottoDettagliato> prodottiDettagliati = new ArrayList<>();
        // Query che unisce Prodotto e CasePC per filtrare per formato
        String query = "SELECT p.* FROM Prodotto p JOIN CasePC c ON p.ProdottoID = c.CasePcID WHERE c.Formato = ?";

        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, formato);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Prodotto p = prodottoDAO.extractFromResultSet(rs);
                ProdottoDettagliato dto = new ProdottoDettagliato(p);
                prodottiDettagliati.add(dto);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return prodottiDettagliati;
    }

    /**
     * Recupera un singolo prodotto con tutti i suoi dettagli specifici,
     * a prescindere dalla sua categoria.
     * @param prodottoId L'ID del prodotto da recuperare.
     * @return Un ProdottoDettagliato popolato con tutti i dati disponibili, o null se non trovato.
     */
    public ProdottoDettagliato doRetrieveByIdWithDetails(int prodottoId) {
        ProdottoDettagliato dto = null;

        // Query complessa con LEFT JOIN su tutte le tabelle di specializzazione
        String query = "SELECT p.*, h.CategoriaHardware, pe.CategoriaPeriferica, " +
                "cpu.Chipset, cpu.FrequenzaGHz, cpu.Core, cpu.Socket AS CpuSocket, cpu.Cache, " +
                "gpu.VramGB, gpu.NumeroCore, " +
                "ram.Tipo AS RamTipo, ram.DimensioneGB, ram.FrequenzaMHz, " +
                "psu.PotenzaWatt, psu.Certificazione, " +
                "sm.Socket AS SmSocket, sm.Formato, " +
                "cpc.Formato AS CaseFormato, cpc.isRGB, " +
                "a.CapacitaGB, a.VelocitaMbs, a.Tipo AS ArchiviazioneTipo, " +
                "m.Tasti, m.DPI, " +
                "t.Taglia, t.Tipo AS TastieraTipo, " +
                "mon.FrequenzaHz, mon.Risoluzione, mon.DimensioneInch, " +
                "cuf.Tipo AS CuffieTipo " +
                "FROM Prodotto p " +
                "LEFT JOIN Hardware h ON p.ProdottoID = h.HardwareID " +
                "LEFT JOIN Periferica pe ON p.ProdottoID = pe.PerifericaID " +
                "LEFT JOIN CPU cpu ON h.HardwareID = cpu.CpuID " +
                "LEFT JOIN GPU gpu ON h.HardwareID = gpu.GpuID " +
                "LEFT JOIN RAM ram ON h.HardwareID = ram.RamID " +
                "LEFT JOIN PSU psu ON h.HardwareID = psu.PsuID " +
                "LEFT JOIN SchedaMadre sm ON h.HardwareID = sm.SchedaMadreID " +
                "LEFT JOIN CasePC cpc ON h.HardwareID = cpc.CasePcID " +
                "LEFT JOIN Archiviazione a ON h.HardwareID = a.ArchiviazioneID " +
                "LEFT JOIN Mouse m ON pe.PerifericaID = m.MouseID " +
                "LEFT JOIN Tastiera t ON pe.PerifericaID = t.TastieraID " +
                "LEFT JOIN Monitor mon ON pe.PerifericaID = mon.MonitorID " +
                "LEFT JOIN Cuffie cuf ON pe.PerifericaID = cuf.CuffieID " +
                "WHERE p.ProdottoID = ?";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, prodottoId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // 1. Estrai il Prodotto base
                Prodotto p = prodottoDAO.extractFromResultSet(rs);
                // 2. Crea il DTO
                dto = new ProdottoDettagliato(p);

                // 3. Popola il DTO con tutti i dettagli specifici (saranno null o 0 se non applicabili)
                dto.setCategoriaHardware(rs.getString("CategoriaHardware"));
                dto.setCategoriaPeriferica(rs.getString("CategoriaPeriferica"));

                // --- HARDWARE ---
                // CPU
                dto.setChipset(rs.getString("Chipset"));
                dto.setFrequenzaGHz(rs.getFloat("FrequenzaGHz"));
                dto.setCore(rs.getInt("Core"));
                dto.setSocket(rs.getString("CpuSocket"));
                dto.setCache(rs.getInt("Cache"));

                // GPU
                dto.setVramGB(rs.getInt("VramGB"));
                dto.setNumeroCore(rs.getInt("NumeroCore"));

                // RAM
                dto.setRamTipo(rs.getString("RamTipo")); // Usa l'alias
                dto.setDimensioneGB(rs.getInt("DimensioneGB"));
                dto.setFrequenzaMHz(rs.getInt("FrequenzaMHz"));

                // PSU
                dto.setPotenzaWatt(rs.getInt("PotenzaWatt"));
                dto.setCertificazione(rs.getString("Certificazione"));

                // SchedaMadre
                // Il socket viene già impostato da CPU, ma potremmo volerlo anche qui.
                // Per evitare conflitti, la query usa alias diversi.
                // dto.setSocket(rs.getString("SmSocket")); // Se necessario
                dto.setFormato(rs.getString("Formato")); // Formato SchedaMadre

                // CasePC
                // dto.setFormato(rs.getString("CaseFormato")); // Se necessario distinguere da SchedaMadre
                dto.setRGB(rs.getBoolean("isRGB"));

                // Archiviazione
                dto.setCapacitaGB(rs.getInt("CapacitaGB"));
                dto.setVelocitaMbs(rs.getInt("VelocitaMbs"));
                dto.setArchiviazioneTipo(rs.getString("ArchiviazioneTipo")); // Usa l'alias

                // --- PERIFERICHE ---
                // Mouse
                dto.setTasti(rs.getInt("Tasti"));
                dto.setDpi(rs.getInt("DPI"));

                // Tastiera
                dto.setTaglia(rs.getString("Taglia"));
                dto.setTastieraTipo(rs.getString("TastieraTipo")); // Usa l'alias

                // Monitor
                dto.setFrequenzaHz(rs.getInt("FrequenzaHz"));
                dto.setRisoluzione(rs.getString("Risoluzione"));
                dto.setDimensioneInch(rs.getFloat("DimensioneInch"));

                // Cuffie
                dto.setCuffieTipo(rs.getString("CuffieTipo")); // Usa l'alias
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return dto;
    }

    public List<ProdottoDettagliato> doRetrieveAllCasesWithDetails() {
    List<ProdottoDettagliato> prodottiDettagliati = new ArrayList<>();

    // Query che unisce Prodotto e CasePC per ottenere i dettagli specifici
    String query = "SELECT p.*, cpc.Formato, cpc.isRGB FROM Prodotto p JOIN CasePC cpc ON p.ProdottoID = cpc.CasePcID";

    try (Connection con = ConPool.getConnection();
         PreparedStatement ps = con.prepareStatement(query);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            // 1. Estrai l'oggetto Prodotto base usando il metodo helper del ProdottoDAO
            //    (Assicurati che prodottoDAO sia un'istanza di classe in ProdottoDettagliatoDAO)
            Prodotto p = prodottoDAO.extractFromResultSet(rs);

            // 2. Crea il DTO a partire dal Prodotto base
            ProdottoDettagliato dto = new ProdottoDettagliato(p);

            // 3. Aggiungi i dettagli specifici del CasePC al DTO
            dto.setFormato(rs.getString("Formato"));
            dto.setRGB(rs.getBoolean("isRGB"));

            prodottiDettagliati.add(dto);
        }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    return prodottiDettagliati;
}

public List<ProdottoDettagliato> convertToDettagliato(List<Prodotto> prodotti) {
    // Se la lista di input è nulla o vuota, restituisci una nuova lista vuota per sicurezza
    if (prodotti == null || prodotti.isEmpty()) {
        return new ArrayList<>();
    }

    // Crea una nuova lista per contenere i DTO
    List<ProdottoDettagliato> dtos = new ArrayList<>();

    // Itera su ogni Prodotto nella lista di input
    for (Prodotto p : prodotti) {
        // Per ogni Prodotto, crea un nuovo ProdottoDettagliato
        // e passagli l'oggetto Prodotto nel costruttore.
        dtos.add(new ProdottoDettagliato(p));
    }

    // Restituisci la nuova lista di DTO
    return dtos;
}

}
    
