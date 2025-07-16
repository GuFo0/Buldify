package model.dao;

import model.bean.Ram;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RamDAO {

    private Ram extractFromResultSet(ResultSet rs) throws SQLException {
        Ram ram = new Ram();
        ram.setRamID(rs.getInt("RamID"));
        ram.setTipo(rs.getString("Tipo"));
        ram.setDimensioneGB(rs.getInt("DimensioneGB"));
        ram.setFrequenzaMHz(rs.getInt("FrequenzaMHz"));
        return ram;
    }

    public List<Ram> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM RAM");
            ResultSet rs = ps.executeQuery();
            List<Ram> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Ram doRetrieveById(int ramID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM RAM WHERE RamID=?");
            ps.setInt(1, ramID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Ram ram) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO RAM (RamID, Tipo, DimensioneGB, FrequenzaMHz) VALUES(?, ?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, ram.getRamID());
            ps.setObject(2, ram.getTipo());
            ps.setObject(3, ram.getDimensioneGB());
            ps.setObject(4, ram.getFrequenzaMHz());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Ram ram) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE RAM SET Tipo=?, DimensioneGB=?, FrequenzaMHz=? WHERE RamID = ?"
            );
            ps.setObject(1, ram.getTipo());
            ps.setObject(2, ram.getDimensioneGB());
            ps.setObject(3, ram.getFrequenzaMHz());
            ps.setObject(4, ram.getRamID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int ramID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM RAM WHERE RamID=?");
            ps.setInt(1, ramID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
