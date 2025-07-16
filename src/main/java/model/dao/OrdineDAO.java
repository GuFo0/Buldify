package model.dao;

import model.bean.Ordine;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrdineDAO {

    private Ordine extractFromResultSet(ResultSet rs) throws SQLException {
        Ordine ordine = new Ordine();
        ordine.setOrdineID(rs.getInt("OrdineID"));
        ordine.setDataOrdine(rs.getTimestamp("DataOrdine"));
        ordine.setTotale(rs.getDouble("Totale"));
        ordine.setStato(Ordine.StatoOrdine.valueOf(rs.getString("Stato").trim()));
        ordine.setClienteID(rs.getInt("ClienteID")); // This was correct
        ordine.setIndirizzoSpedizione(rs.getString("IndirizzoSpedizione"));
        ordine.setCAPSpedizione(rs.getString("CAPSpedizione"));
        return ordine;
    }

    public List<Ordine> doRetrieveAll() {
        // ... (This method is correct, no changes needed)
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Ordine");
            ResultSet rs = ps.executeQuery();
            List<Ordine> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Ordine doRetrieveById(int ordineID) {
        // ... (This method is correct, no changes needed)
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Ordine WHERE OrdineID=?");
            ps.setInt(1, ordineID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // --- CORRECTED doSave METHOD ---
    public void doSave(Ordine ordine) {
        try (Connection con = ConPool.getConnection()) {
            // The INSERT statement now correctly includes ClienteID
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Ordine (DataOrdine, Totale, Stato, ClienteID, IndirizzoSpedizione, CAPSpedizione) VALUES(?,?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setTimestamp(1, ordine.getDataOrdine());
            ps.setDouble(2, ordine.getTotale());
            ps.setString(3, ordine.getStato().name());
            ps.setInt(4, ordine.getClienteID()); // The crucial parameter
            ps.setString(5, ordine.getIndirizzoSpedizione());
            ps.setString(6, ordine.getCAPSpedizione());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            ordine.setOrdineID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // --- CORRECTED doUpdate METHOD ---
    public void doUpdate(Ordine ordine) {
        try (Connection con = ConPool.getConnection()) {
            // The UPDATE statement now correctly includes ClienteID
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Ordine SET DataOrdine=?, Totale=?, Stato=?, ClienteID=?, IndirizzoSpedizione=?, CAPSpedizione=? WHERE OrdineID=?"
            );
            ps.setTimestamp(1, ordine.getDataOrdine());
            ps.setDouble(2, ordine.getTotale());
            ps.setString(3, ordine.getStato().name());
            ps.setInt(4, ordine.getClienteID()); // The crucial parameter
            ps.setString(5, ordine.getIndirizzoSpedizione());
            ps.setString(6, ordine.getCAPSpedizione());
            ps.setInt(7, ordine.getOrdineID()); // WHERE clause

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int ordineID) {
        // ... (This method is correct, no changes needed)
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Ordine WHERE OrdineID=?");
            ps.setInt(1, ordineID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Ordine> doRetrieveByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Ordine WHERE ClienteID = ? ORDER BY DataOrdine DESC");
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            List<Ordine> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
}
}