package model.dao;

import model.bean.Ssd;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SsdDAO {

    private Ssd extractFromResultSet(ResultSet rs) throws SQLException {
        Ssd ssd = new Ssd();
        ssd.setSsdID(rs.getInt("SsdID"));
        ssd.setTipo(rs.getString("Tipo"));
        return ssd;
    }

    public List<Ssd> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM SSD");
            ResultSet rs = ps.executeQuery();
            List<Ssd> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Ssd doRetrieveById(int ssdID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM SSD WHERE SsdID=?");
            ps.setInt(1, ssdID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Ssd ssd) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO SSD (SsdID, Tipo) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, ssd.getSsdID());
            ps.setObject(2, ssd.getTipo());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Ssd ssd) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE SSD SET Tipo=? WHERE SsdID = ?"
            );
            ps.setObject(1, ssd.getTipo());
            ps.setObject(2, ssd.getSsdID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int ssdID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM SSD WHERE SsdID=?");
            ps.setInt(1, ssdID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
