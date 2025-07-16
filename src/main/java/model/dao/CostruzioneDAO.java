package model.dao;

import model.bean.Costruzione;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CostruzioneDAO {

    /**
     * Extracts a Costruzione object from a ResultSet.
     * Uses getObject() for nullable Integer fields to correctly handle SQL NULLs.
     */
    private Costruzione extractFromResultSet(ResultSet rs) throws SQLException {
        Costruzione costruzione = new Costruzione();
        costruzione.setBuildID(rs.getInt("BuildID"));
        costruzione.setCpuID(rs.getInt("CpuID"));
        costruzione.setGpuID(rs.getInt("GpuID"));
        costruzione.setRamID(rs.getInt("RamID"));
        costruzione.setPsuID(rs.getInt("PsuID"));
        costruzione.setSchedaMadreID(rs.getInt("SchedaMadreID"));
        costruzione.setCasePcID(rs.getInt("CasePcID"));
        costruzione.setArchiviazioneID(rs.getInt("ArchiviazioneID"));

        // CRITICAL: Use getObject to correctly handle potential NULL values for optional foreign keys.
        costruzione.setCuffieID((Integer) rs.getObject("CuffieID"));
        costruzione.setMonitorID((Integer) rs.getObject("MonitorID"));
        costruzione.setMouseID((Integer) rs.getObject("MouseID"));
        costruzione.setTastieraID((Integer) rs.getObject("TastieraID"));
        return costruzione;
    }

    public List<Costruzione> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Costruzione");
            ResultSet rs = ps.executeQuery();
            List<Costruzione> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Costruzione doRetrieveById(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Costruzione WHERE BuildID=?");
            ps.setInt(1, buildID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Costruzione costruzione) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Costruzione (BuildID, CpuID, GpuID, RamID, PsuID, SchedaMadreID, CasePcID, ArchiviazioneID, CuffieID, MonitorID, MouseID, TastieraID) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)",
                    Statement.NO_GENERATED_KEYS
            );
            // Required fields
            ps.setInt(1, costruzione.getBuildID());
            ps.setInt(2, costruzione.getCpuID());
            ps.setInt(3, costruzione.getGpuID());
            ps.setInt(4, costruzione.getRamID());
            ps.setInt(5, costruzione.getPsuID());
            ps.setInt(6, costruzione.getSchedaMadreID());
            ps.setInt(7, costruzione.getCasePcID());
            ps.setInt(8, costruzione.getArchiviazioneID());

            // CRITICAL: Use setObject for nullable Integer fields. This correctly sends NULL to the DB if the Java object is null.
            ps.setObject(9, costruzione.getCuffieID());
            ps.setObject(10, costruzione.getMonitorID());
            ps.setObject(11, costruzione.getMouseID());
            ps.setObject(12, costruzione.getTastieraID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Costruzione costruzione) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Costruzione SET CpuID=?, GpuID=?, RamID=?, PsuID=?, SchedaMadreID=?, CasePcID=?, ArchiviazioneID=?, CuffieID=?, MonitorID=?, MouseID=?, TastieraID=? WHERE BuildID=?"
            );
            // Required fields
            ps.setInt(1, costruzione.getCpuID());
            ps.setInt(2, costruzione.getGpuID());
            ps.setInt(3, costruzione.getRamID());
            ps.setInt(4, costruzione.getPsuID());
            ps.setInt(5, costruzione.getSchedaMadreID());
            ps.setInt(6, costruzione.getCasePcID());
            ps.setInt(7, costruzione.getArchiviazioneID());

            // Optional fields using setObject
            ps.setObject(8, costruzione.getCuffieID());
            ps.setObject(9, costruzione.getMonitorID());
            ps.setObject(10, costruzione.getMouseID());
            ps.setObject(11, costruzione.getTastieraID());

            // WHERE clause
            ps.setInt(12, costruzione.getBuildID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Costruzione WHERE BuildID=?");
            ps.setInt(1, buildID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}