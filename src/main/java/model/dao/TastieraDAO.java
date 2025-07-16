package model.dao;

import model.bean.Tastiera;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TastieraDAO {

    private Tastiera extractFromResultSet(ResultSet rs) throws SQLException {
        Tastiera tastiera = new Tastiera();
        tastiera.setTastieraID(rs.getInt("TastieraID"));
        tastiera.setTaglia(rs.getString("Taglia"));
        tastiera.setTipo(rs.getString("Tipo"));
        return tastiera;
    }

    public List<Tastiera> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Tastiera");
            ResultSet rs = ps.executeQuery();
            List<Tastiera> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Tastiera doRetrieveById(int tastieraID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Tastiera WHERE TastieraID=?");
            ps.setInt(1, tastieraID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Tastiera tastiera) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Tastiera (TastieraID, Taglia, Tipo) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, tastiera.getTastieraID());
            ps.setObject(2, tastiera.getTaglia());
            ps.setObject(3, tastiera.getTipo());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Tastiera tastiera) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Tastiera SET Taglia=?, Tipo=? WHERE TastieraID = ?"
            );
            ps.setObject(1, tastiera.getTaglia());
            ps.setObject(2, tastiera.getTipo());
            ps.setObject(3, tastiera.getTastieraID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int tastieraID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Tastiera WHERE TastieraID=?");
            ps.setInt(1, tastieraID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
