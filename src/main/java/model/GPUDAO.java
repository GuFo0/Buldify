package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GPUDAO {

    protected void doSave(GPU gpu) throws SQLException {
        String sql = "INSERT INTO GPU (GpuID, VramGB, NumeroCore) VALUES (?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, gpu.getId());
            stmt.setInt(2, gpu.getVram());
            stmt.setInt(3, gpu.getNumeroCore());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(GPU gpu) throws SQLException {
        String sql = "UPDATE GPU SET VramGB = ?, NumeroCore = ? WHERE GpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, gpu.getVram());
            stmt.setInt(2, gpu.getNumeroCore());
            stmt.setInt(3, gpu.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM GPU WHERE GpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected GPU doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM GPU WHERE GpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    GPU gpu = new GPU();
                    gpu.setId(id);
                    gpu.setVram(rs.getInt("VramGB"));
                    gpu.setNumeroCore(rs.getInt("NumeroCore"));
                    return gpu;
                }
            }
        }
        return null;
    }

    public List<GPU> doRetriveAll() throws SQLException {
        List<GPU> gpus = new ArrayList<>();
        String sql = "SELECT * FROM GPU";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                GPU gpu = new GPU();
                gpu.setId(rs.getInt("GpuID"));
                gpu.setVram(rs.getInt("VramGB"));
                gpu.setNumeroCore(rs.getInt("NumeroCore"));
                gpus.add(gpu);
            }
        }
        return gpus;
    }
}
