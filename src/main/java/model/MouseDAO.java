package model;
/*TODO CRUD NON COMPLETO*/

import java.sql.*;

public class MouseDAO {
    public void doSave(Mouse mouse) throws SQLException {
        String sql = "INSERT INTO Mouse (MouseID, Tasti, DPI) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, mouse.getId());
            stmt.setInt(2, mouse.getTasti());
            stmt.setInt(3, mouse.getDpi());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Mouse WHERE MouseID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
