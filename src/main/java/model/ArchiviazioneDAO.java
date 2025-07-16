package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArchiviazioneDAO {

    protected void doSave(Archiviazione a) throws SQLException {
        String sql = "INSERT INTO Archiviazione (ArchiviazioneID, CapacitaGB, VelocitaMbs, Tipo) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, a.getId());
            stmt.setInt(2, a.getCapacitaGB());
            stmt.setInt(3, a.getVelocitaMbs());
            stmt.setString(4, a.getTipo());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(Archiviazione a) throws SQLException {
        String sql = "UPDATE Archiviazione SET CapacitaGB = ?, VelocitaMbs = ?, Tipo = ? WHERE ArchiviazioneID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, a.getCapacitaGB());
            stmt.setInt(2, a.getVelocitaMbs());
            stmt.setString(3, a.getTipo());
            stmt.setInt(4, a.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Archiviazione WHERE ArchiviazioneID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected Archiviazione doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM Archiviazione WHERE ArchiviazioneID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Archiviazione a = new Archiviazione();
                    a.setId(id);
                    a.setCapacitaGB(rs.getInt("CapacitaGB"));
                    a.setVelocitaMbs(rs.getInt("VelocitaMbs"));
                    a.setTipo(rs.getString("Tipo"));
                    return a;
                }
            }
        }
        return null;
    }

    public List<Archiviazione> doRetriveAll() throws SQLException {
        List<Archiviazione> list = new ArrayList<>();
        String sql = "SELECT * FROM Archiviazione";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Archiviazione a = new Archiviazione();
                a.setId(rs.getInt("ArchiviazioneID"));
                a.setCapacitaGB(rs.getInt("CapacitaGB"));
                a.setVelocitaMbs(rs.getInt("VelocitaMbs"));
                a.setTipo(rs.getString("Tipo"));
                list.add(a);
            }
        }
        return list;
    }
}
