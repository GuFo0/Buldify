package model.dao;

import model.bean.Hardware;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HardwareDAO {

    private Hardware extractFromResultSet(ResultSet rs) throws SQLException {
        Hardware hardware = new Hardware();
        hardware.setHardwareID(rs.getInt("HardwareID"));
        hardware.setCategoriaHardware(model.bean.Hardware.CategoriaHardware.valueOf(rs.getString("CategoriaHardware").trim()));
        return hardware;
    }

    public List<Hardware> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Hardware");
            ResultSet rs = ps.executeQuery();
            List<Hardware> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Hardware doRetrieveById(int hardwareID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Hardware WHERE HardwareID=?");
            ps.setInt(1, hardwareID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Hardware hardware) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Hardware (HardwareID, CategoriaHardware) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, hardware.getHardwareID());
            ps.setObject(2, hardware.getCategoriaHardware().name());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Hardware hardware) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Hardware SET CategoriaHardware=? WHERE HardwareID = ?"
            );
            ps.setObject(1, hardware.getCategoriaHardware().name());
            ps.setObject(2, hardware.getHardwareID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int hardwareID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Hardware WHERE HardwareID=?");
            ps.setInt(1, hardwareID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
