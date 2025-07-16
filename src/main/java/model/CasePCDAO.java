package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CasePCDAO {

    protected void doSave(CasePC c) throws SQLException {
        String sql = "INSERT INTO CasePC (CasePcID, Formato, isRGB) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, c.getId());
            stmt.setString(2, c.getFormato());
            stmt.setBoolean(3, c.isRgb());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(CasePC c) throws SQLException {
        String sql = "UPDATE CasePC SET Formato = ?, isRGB = ? WHERE CasePcID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, c.getFormato());
            stmt.setBoolean(2, c.isRgb());
            stmt.setInt(3, c.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM CasePC WHERE CasePcID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected CasePC doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM CasePC WHERE CasePcID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CasePC c = new CasePC();
                    c.setId(id);
                    c.setFormato(rs.getString("Formato"));
                    c.setRgb(rs.getBoolean("isRGB"));
                    return c;
                }
            }
        }
        return null;
    }

    public List<CasePC> doRetriveAll() throws SQLException {
        List<CasePC> list = new ArrayList<>();
        String sql = "SELECT * FROM CasePC";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CasePC c = new CasePC();
                c.setId(rs.getInt("CasePcID"));
                c.setFormato(rs.getString("Formato"));
                c.setRgb(rs.getBoolean("isRGB"));
                list.add(c);
            }
        }
        return list;
    }
}
