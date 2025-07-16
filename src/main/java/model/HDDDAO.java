package model;
/*TODO CRUD NON COMPLETO*/

import java.sql.*;

public class HDDDAO {
    public void doSave(HDD hdd) throws SQLException {
        String sql = "INSERT INTO HDD (HddID, Rpm) VALUES (?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, hdd.getId());
            stmt.setInt(2, hdd.getRpm());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM HDD WHERE HddID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
