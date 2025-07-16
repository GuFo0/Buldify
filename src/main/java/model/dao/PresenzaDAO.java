package model.dao;

import model.bean.Presenza;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PresenzaDAO {

    private Presenza extractFromResultSet(ResultSet rs) throws SQLException {
        Presenza presenza = new Presenza();
        presenza.setCarrelloID(rs.getInt("CarrelloID"));
        presenza.setProdottoID(rs.getInt("ProdottoID"));
        presenza.setQuantita(rs.getInt("Quantita"));
        return presenza;
    }

    public List<Presenza> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Presenza");
            ResultSet rs = ps.executeQuery();
            List<Presenza> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Presenza doRetrieveByIds(int carrelloID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Presenza WHERE CarrelloID = ? AND ProdottoID = ?");
            ps.setObject(1, carrelloID);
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

    public void doSave(Presenza presenza) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Presenza (CarrelloID, ProdottoID, Quantita) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, presenza.getCarrelloID());
            ps.setObject(2, presenza.getProdottoID());
            ps.setObject(3, presenza.getQuantita());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Presenza presenza) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Presenza SET Quantita=? WHERE CarrelloID = ? AND ProdottoID = ?"
            );
            ps.setObject(1, presenza.getQuantita());
            ps.setObject(2, presenza.getCarrelloID());
            ps.setObject(3, presenza.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int carrelloID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Presenza WHERE CarrelloID = ? AND ProdottoID = ?");
            ps.setObject(1, carrelloID);
            ps.setObject(2, prodottoID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
