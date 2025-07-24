package model.dao;

import model.bean.Carrello;
import util.ConPool;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO {

    private Carrello extractFromResultSet(ResultSet rs) throws SQLException {
        Carrello c = new Carrello();
        c.setCarrelloItemID(rs.getInt("CarrelloItemID"));
        c.setClienteID(rs.getInt("ClienteID"));
        c.setProdottoID(rs.getInt("ProdottoID"));
        c.setQuantita(rs.getInt("Quantita"));
        // Usa getObject che gestisce correttamente i NULL
        c.setBuildID((Integer) rs.getObject("BuildID"));
        return c;
    }

    /**
     * Recupera un item specifico del carrello in base al suo contesto (prodotto e build).
     * Gestisce correttamente il caso in cui buildId è null (prodotti singoli).
     */
    public Carrello doRetrieveByContext(int clienteId, int prodottoId, Integer buildId) {
        String query;
        // --- LOGICA CHIAVE: Costruisce la query dinamicamente ---
        if (buildId == null) {
            query = "SELECT * FROM Carrello WHERE ClienteID = ? AND ProdottoID = ? AND BuildID IS NULL";
        } else {
            query = "SELECT * FROM Carrello WHERE ClienteID = ? AND ProdottoID = ? AND BuildID = ?";
        }

        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, clienteId);
            ps.setInt(2, prodottoId);
            if (buildId != null) {
                ps.setInt(3, buildId);
            }
            ResultSet rs = ps.executeQuery();
            return rs.next() ? extractFromResultSet(rs) : null;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public List<Carrello> doRetrieveByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE ClienteID = ?");
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            List<Carrello> list = new ArrayList<>();
            while (rs.next()) { list.add(extractFromResultSet(rs)); }
            return list;
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void doSave(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Carrello (ClienteID, ProdottoID, Quantita, BuildID) VALUES (?, ?, ?, ?)",
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setInt(1, carrello.getClienteID());
            ps.setInt(2, carrello.getProdottoID());
            ps.setInt(3, carrello.getQuantita());
            // setObject è perfetto per gestire Integer che possono essere null
            ps.setObject(4, carrello.getBuildID());
            if (ps.executeUpdate() != 1) { throw new RuntimeException("INSERT error."); }

            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            carrello.setCarrelloItemID(rs.getInt(1));
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void doUpdate(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE Carrello SET Quantita = ? WHERE CarrelloItemID = ?");
            ps.setInt(1, carrello.getQuantita());
            ps.setInt(2, carrello.getCarrelloItemID());
            if (ps.executeUpdate() != 1) { throw new RuntimeException("UPDATE error."); }
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void doDelete(int carrelloItemId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE CarrelloItemID = ?");
            ps.setInt(1, carrelloItemId);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void doDeleteByBuildId(int clienteId, int buildId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ? AND BuildID = ?");
            ps.setInt(1, clienteId);
            ps.setInt(2, buildId);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }

    public void doDeleteByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ?");
            ps.setInt(1, clienteId);
            ps.executeUpdate();
        } catch (SQLException e) { throw new RuntimeException(e); }
    }
}