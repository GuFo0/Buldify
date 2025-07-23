package model.dao;

import model.bean.Carrello;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarrelloDAO {

    private Carrello extractFromResultSet(ResultSet rs) throws SQLException {
        Carrello carrello = new Carrello();
        carrello.setClienteID(rs.getInt("ClienteID"));
        carrello.setProdottoID(rs.getInt("ProdottoID"));
        carrello.setQuantita(rs.getInt("Quantita"));
        // Usa getObject per gestire correttamente i valori NULL
        carrello.setBuildID((Integer) rs.getObject("BuildID"));
        return carrello;
    }

    public List<Carrello> doRetrieveByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE ClienteID = ?");
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            List<Carrello> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Carrello doRetrieveByIds(int clienteId, int prodottoId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE ClienteID = ? AND ProdottoID = ?");
            ps.setInt(1, clienteId);
            ps.setInt(2, prodottoId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Carrello (ClienteID, ProdottoID, Quantita, BuildID) VALUES (?, ?, ?, ?)"
            );
            ps.setInt(1, carrello.getClienteID());
            ps.setInt(2, carrello.getProdottoID());
            ps.setInt(3, carrello.getQuantita());
            // Usa setObject per gestire correttamente i valori Integer (che possono essere null)
            ps.setObject(4, carrello.getBuildID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Carrello carrello) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE Carrello SET Quantita = ?, BuildID = ? WHERE ClienteID = ? AND ProdottoID = ?"
            );
            ps.setInt(1, carrello.getQuantita());
            ps.setObject(2, carrello.getBuildID());
            ps.setInt(3, carrello.getClienteID());
            ps.setInt(4, carrello.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int clienteId, int prodottoId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ? AND ProdottoID = ?");
            ps.setInt(1, clienteId);
            ps.setInt(2, prodottoId);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Nuovo metodo per svuotare il carrello di un utente dopo il checkout
    public void doDeleteByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ?");
            ps.setInt(1, clienteId);
            ps.executeUpdate(); // Non controlliamo il numero di righe, potrebbe essere 0
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // In CarrelloDAO.java
    public void doDeleteByBuildId(int clienteId, int buildId) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ? AND BuildID = ?");
            ps.setInt(1, clienteId);
            ps.setInt(2, buildId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}