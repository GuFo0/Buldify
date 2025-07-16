package model.dao;

import model.bean.Monitor;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MonitorDAO {

    private Monitor extractFromResultSet(ResultSet rs) throws SQLException {
        Monitor monitor = new Monitor();
        monitor.setMonitorID(rs.getInt("MonitorID"));
        monitor.setFrequenzaHz(rs.getInt("FrequenzaHz"));
        monitor.setRisoluzione(rs.getString("Risoluzione"));
        monitor.setDimensioneInch(rs.getFloat("DimensioneInch"));
        return monitor;
    }

    public List<Monitor> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Monitor");
            ResultSet rs = ps.executeQuery();
            List<Monitor> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Monitor doRetrieveById(int monitorID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Monitor WHERE MonitorID=?");
            ps.setInt(1, monitorID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Monitor monitor) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Monitor (MonitorID, FrequenzaHz, Risoluzione, DimensioneInch) VALUES(?, ?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, monitor.getMonitorID());
            ps.setObject(2, monitor.getFrequenzaHz());
            ps.setObject(3, monitor.getRisoluzione());
            ps.setObject(4, monitor.getDimensioneInch());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Monitor monitor) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Monitor SET FrequenzaHz=?, Risoluzione=?, DimensioneInch=? WHERE MonitorID = ?"
            );
            ps.setObject(1, monitor.getFrequenzaHz());
            ps.setObject(2, monitor.getRisoluzione());
            ps.setObject(3, monitor.getDimensioneInch());
            ps.setObject(4, monitor.getMonitorID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int monitorID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Monitor WHERE MonitorID=?");
            ps.setInt(1, monitorID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
