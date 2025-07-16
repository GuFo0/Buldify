package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SchedaMadreDAO {

    protected void doSave(SchedaMadre sm) throws SQLException {
        String sql = "INSERT INTO SchedaMadre (SchedaMadreID, Socket, Formato) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, sm.getId());
            stmt.setString(2, sm.getSocket());
            stmt.setString(3, sm.getFormato().name());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(SchedaMadre sm) throws SQLException {
        String sql = "UPDATE SchedaMadre SET Socket = ?, Formato = ? WHERE SchedaMadreID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, sm.getSocket());
            stmt.setString(2, sm.getFormato().name());
            stmt.setInt(3, sm.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM SchedaMadre WHERE SchedaMadreID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected SchedaMadre doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM SchedaMadre WHERE SchedaMadreID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    SchedaMadre sm = new SchedaMadre();
                    sm.setId(id);
                    sm.setSocket(rs.getString("Socket"));
                    sm.setFormato(SchedaMadre.Formato.valueOf(rs.getString("Formato")));
                    return sm;
                }
            }
        }
        return null;
    }

    public List<SchedaMadre> doRetriveAll() throws SQLException {
        List<SchedaMadre> list = new ArrayList<>();
        String sql = "SELECT * FROM SchedaMadre";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                SchedaMadre sm = new SchedaMadre();
                sm.setId(rs.getInt("SchedaMadreID"));
                sm.setSocket(rs.getString("Socket"));
                sm.setFormato(SchedaMadre.Formato.valueOf(rs.getString("Formato")));
                list.add(sm);
            }
        }
        return list;
    }
}
