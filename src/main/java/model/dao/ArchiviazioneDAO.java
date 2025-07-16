package model.dao;

import model.bean.Archiviazione;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArchiviazioneDAO {

    private Archiviazione extractFromResultSet(ResultSet rs) throws SQLException {
        Archiviazione archiviazione = new Archiviazione();
        archiviazione.setArchiviazioneID(rs.getInt("ArchiviazioneID"));
        archiviazione.setCapacitaGB(rs.getInt("CapacitaGB"));
        archiviazione.setVelocitaMbs(rs.getInt("VelocitaMbs"));
        archiviazione.setTipo(model.bean.Archiviazione.TipoArchiviazione.valueOf(rs.getString("TipoArchiviazione").trim()));
        return archiviazione;
    }

    public List<Archiviazione> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Archiviazione");
            ResultSet rs = ps.executeQuery();
            List<Archiviazione> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Archiviazione doRetrieveById(int archiviazioneID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Archiviazione WHERE ArchiviazioneID=?");
            ps.setInt(1, archiviazioneID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Archiviazione archiviazione) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Archiviazione (ArchiviazioneID, CapacitaGB, VelocitaMbs, Tipo) VALUES(?, ?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, archiviazione.getArchiviazioneID());
            ps.setObject(2, archiviazione.getCapacitaGB());
            ps.setObject(3, archiviazione.getVelocitaMbs());
            ps.setObject(4, archiviazione.getTipo().name());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Archiviazione archiviazione) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Archiviazione SET CapacitaGB=?, VelocitaMbs=?, Tipo=? WHERE ArchiviazioneID = ?"
            );
            ps.setObject(1, archiviazione.getCapacitaGB());
            ps.setObject(2, archiviazione.getVelocitaMbs());
            ps.setObject(3, archiviazione.getTipo().name());
            ps.setObject(4, archiviazione.getArchiviazioneID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int archiviazioneID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Archiviazione WHERE ArchiviazioneID=?");
            ps.setInt(1, archiviazioneID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
