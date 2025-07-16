package model;
/*TODO CRUD NON COMPLETO*/

import java.sql.*;

public class SSDDAO {
    public void doSave(SSD ssd) throws SQLException {
        String sql = "INSERT INTO SSD (SsdID, Tipo) VALUES (?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ssd.getId());
            stmt.setString(2, ssd.getTipoSSD());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM SSD WHERE SsdID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
