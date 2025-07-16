package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PSUDAO {

    protected void doSave(PSU psu) throws SQLException {
        String sql = "INSERT INTO PSU (PsuID, PotenzaWatt, Certificazione) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, psu.getId());
            stmt.setInt(2, psu.getPotenzaWatt());
            stmt.setString(3, psu.getCertificazione());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(PSU psu) throws SQLException {
        String sql = "UPDATE PSU SET PotenzaWatt = ?, Certificazione = ? WHERE PsuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, psu.getPotenzaWatt());
            stmt.setString(2, psu.getCertificazione());
            stmt.setInt(3, psu.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM PSU WHERE PsuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected PSU doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM PSU WHERE PsuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    PSU psu = new PSU();
                    psu.setId(id);
                    psu.setPotenzaWatt(rs.getInt("PotenzaWatt"));
                    psu.setCertificazione(rs.getString("Certificazione"));
                    return psu;
                }
            }
        }
        return null;
    }

    public List<PSU> doRetriveAll() throws SQLException {
        List<PSU> psus = new ArrayList<>();
        String sql = "SELECT * FROM PSU";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PSU psu = new PSU();
                psu.setId(rs.getInt("PsuID"));
                psu.setPotenzaWatt(rs.getInt("PotenzaWatt"));
                psu.setCertificazione(rs.getString("Certificazione"));
                psus.add(psu);
            }
        }
        return psus;
    }
}
