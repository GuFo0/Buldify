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
        return carrello;
    }

    public List<Carrello> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello");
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

    public Carrello doRetrieveByIds(int clienteID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE ClienteID = ? AND ProdottoID = ?");
            ps.setObject(1, clienteID);
            ps.setObject(2, prodottoID);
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
                    "INSERT INTO Carrello (ClienteID, ProdottoID, Quantita) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, carrello.getClienteID());
            ps.setObject(2, carrello.getProdottoID());
            ps.setObject(3, carrello.getQuantita());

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
                    "UPDATE Carrello SET Quantita=? WHERE ClienteID = ? AND ProdottoID = ?"
            );
            ps.setObject(1, carrello.getQuantita());
            ps.setObject(2, carrello.getClienteID());
            ps.setObject(3, carrello.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int clienteID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Carrello WHERE ClienteID = ? AND ProdottoID = ?");
            ps.setObject(1, clienteID);
            ps.setObject(2, prodottoID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Carrello> doRetrieveByClienteId(int clienteID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Carrello WHERE ClienteID=?");
            ps.setInt(1, clienteID);
            ResultSet rs = ps.executeQuery();
            ArrayList<Carrello> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
