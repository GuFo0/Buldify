package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RAMDAO {

    protected void doSave(RAM ram) throws SQLException {
        String sql = "INSERT INTO RAM (RamID, Tipo, DimensioneGB, FrequenzaMHz) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ram.getId());
            stmt.setString(2, ram.getTipo());
            stmt.setInt(3, ram.getDimensioneGB());
            stmt.setInt(4, ram.getFrequenzaMHz());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(RAM ram) throws SQLException {
        String sql = "UPDATE RAM SET Tipo = ?, DimensioneGB = ?, FrequenzaMHz = ? WHERE RamID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ram.getTipo());
            stmt.setInt(2, ram.getDimensioneGB());
            stmt.setInt(3, ram.getFrequenzaMHz());
            stmt.setInt(4, ram.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM RAM WHERE RamID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected RAM doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM RAM WHERE RamID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    RAM ram = new RAM();
                    ram.setId(id);
                    ram.setTipo(rs.getString("Tipo"));
                    ram.setDimensioneGB(rs.getInt("DimensioneGB"));
                    ram.setFrequenzaMHz(rs.getInt("FrequenzaMHz"));
                    return ram;
                }
            }
        }
        return null;
    }

    public List<RAM> doRetriveAll() throws SQLException {
        List<RAM> rams = new ArrayList<>();
        String sql = "SELECT * FROM RAM";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                RAM ram = new RAM();
                ram.setId(rs.getInt("RamID"));
                ram.setTipo(rs.getString("Tipo"));
                ram.setDimensioneGB(rs.getInt("DimensioneGB"));
                ram.setFrequenzaMHz(rs.getInt("FrequenzaMHz"));
                rams.add(ram);
            }
        }
        return rams;
    }
}
