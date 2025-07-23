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


}
    
