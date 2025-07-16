package model;
/*TODO CRUD NON COMPLETO*/
import java.sql.*;

public class PerifericaDAO {
    public void doSave(Periferica periferica) throws SQLException {
        String sql = "INSERT INTO Periferica (PerifericaID, CategoriaPeriferica) VALUES (?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, periferica.getId());
            stmt.setString(2, periferica.getCategoriaPeriferica().name());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Periferica WHERE PerifericaID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
