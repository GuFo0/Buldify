package model.dao;

import model.bean.Build;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BuildDAO {

    /**
     * Helper method to extract a Build object from a ResultSet.
     * Handles all fields, including nullable Integer types for optional components.
     */
    private Build extractFromResultSet(ResultSet rs) throws SQLException {
        Build build = new Build();
        build.setBuildID(rs.getInt("BuildID"));
        build.setNome(rs.getString("Nome"));
        build.setCpuID(rs.getInt("CpuID"));
        build.setGpuID(rs.getInt("GpuID"));
        build.setRamID(rs.getInt("RamID"));
        build.setPsuID(rs.getInt("PsuID"));
        build.setSchedaMadreID(rs.getInt("SchedaMadreID"));
        build.setCasePcID(rs.getInt("CasePcID"));
        build.setArchiviazioneID(rs.getInt("ArchiviazioneID"));
        build.setCuffieID((Integer) rs.getObject("CuffieID"));
        build.setMonitorID((Integer) rs.getObject("MonitorID"));
        build.setMouseID((Integer) rs.getObject("MouseID"));
        build.setTastieraID((Integer) rs.getObject("TastieraID"));
        return build;
    }

    public List<Build> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Build");
            ResultSet rs = ps.executeQuery();
            List<Build> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Build doRetrieveById(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Build WHERE BuildID=?");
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

    public void doSave(Build build) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO Build (Nome, CpuID, GpuID, RamID, PsuID, SchedaMadreID, CasePcID, ArchiviazioneID, CuffieID, MonitorID, MouseID, TastieraID) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, build.getNome());
            ps.setInt(2, build.getCpuID());
            ps.setInt(3, build.getGpuID());
            ps.setInt(4, build.getRamID());
            ps.setInt(5, build.getPsuID());
            ps.setInt(6, build.getSchedaMadreID());
            ps.setInt(7, build.getCasePcID());
            ps.setInt(8, build.getArchiviazioneID());
            ps.setObject(9, build.getCuffieID());
            ps.setObject(10, build.getMonitorID());
            ps.setObject(11, build.getMouseID());
            ps.setObject(12, build.getTastieraID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            build.setBuildID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Build build) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE Build SET Nome=?, CpuID=?, GpuID=?, RamID=?, PsuID=?, SchedaMadreID=?, CasePcID=?, ArchiviazioneID=?, CuffieID=?, MonitorID=?, MouseID=?, TastieraID=? WHERE BuildID=?"
            );
            ps.setString(1, build.getNome());
            ps.setInt(2, build.getCpuID());
            ps.setInt(3, build.getGpuID());
            ps.setInt(4, build.getRamID());
            ps.setInt(5, build.getPsuID());
            ps.setInt(6, build.getSchedaMadreID());
            ps.setInt(7, build.getCasePcID());
            ps.setInt(8, build.getArchiviazioneID());
            ps.setObject(9, build.getCuffieID());
            ps.setObject(10, build.getMonitorID());
            ps.setObject(11, build.getMouseID());
            ps.setObject(12, build.getTastieraID());
            ps.setInt(13, build.getBuildID()); // WHERE clause

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Build WHERE BuildID=?");
            ps.setInt(1, buildID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Build> doRetrieveAllWithComponents() {
        try (Connection con = ConPool.getConnection()) {
            // La query è ora molto più semplice, non sono necessari JOIN
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Build");
            ResultSet rs = ps.executeQuery();
            List<Build> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Recupera TUTTE le build pubbliche unendo la tabella Build con BuildPubblica.
     * @return Una lista di oggetti Build che sono pubblici.
     */
    public List<Build> doRetrieveAllPublic() {
        try (Connection con = ConPool.getConnection()) {
            String query = "SELECT b.* FROM Build b JOIN BuildPubblica bp ON b.BuildID = bp.BuildPubblicaID";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            List<Build> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs)); // Riusiamo il nostro metodo helper
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Recupera tutte le build private associate a un cliente specifico.
     * @param clienteId L'ID del cliente di cui recuperare le build.
     * @return Una lista di oggetti Build che sono privati e appartengono all'utente.
     */
    public List<Build> doRetrievePrivateByClienteId(int clienteId) {
        try (Connection con = ConPool.getConnection()) {
            String query = "SELECT b.* FROM Build b JOIN BuildPrivata bp ON b.BuildID = bp.BuildPrivataID WHERE bp.ClienteID = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, clienteId);
            ResultSet rs = ps.executeQuery();
            List<Build> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}