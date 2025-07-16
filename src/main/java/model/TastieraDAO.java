package model;
/*TODO CRUD NON COMPLETO*/
import java.sql.*;

public class TastieraDAO {
    public void doSave(Tastiera tastiera) throws SQLException {
        String sql = "INSERT INTO Tastiera (TastieraID, Taglia, Tipo) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, tastiera.getId());
            stmt.setString(2, tastiera.getTaglia());
            stmt.setString(3, tastiera.getTipo());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Tastiera WHERE TastieraID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
