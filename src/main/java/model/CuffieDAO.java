package model;
/*TODO CRUD NON COMPLETO*/

import java.sql.*;

public class CuffieDAO {
    public void doSave(Cuffie cuffie) throws SQLException {
        String sql = "INSERT INTO Cuffie (CuffieID, Tipo) VALUES (?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cuffie.getId());
            stmt.setString(2, cuffie.getTipo());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Cuffie WHERE CuffieID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
