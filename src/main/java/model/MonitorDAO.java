package model;
/*TODO CRUD NON COMPLETO*/

import java.sql.*;

public class MonitorDAO {
    public void doSave(Monitor monitor) throws SQLException {
        String sql = "INSERT INTO Monitor (MonitorID, FrequenzaHz, Risoluzione, DimensioneInch) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, monitor.getId());
            stmt.setInt(2, monitor.getFrequenzaHz());
            stmt.setString(3, monitor.getRisoluzione());
            stmt.setFloat(4, monitor.getDimensioneInch());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM Monitor WHERE MonitorID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
