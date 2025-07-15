package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CPUDAO {

    protected void doSave(CPU cpu) throws SQLException {
        String sql = "INSERT INTO CPU (CpuID, Chipset, FrequenzaGHz, Core, Socket, Cache) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cpu.getId()); // deve essere già stato impostato da ProdottoDAO
            stmt.setString(2, cpu.getChipset());
            stmt.setDouble(3, cpu.getFrequenza());
            stmt.setInt(4, cpu.getNumeroCore());
            stmt.setString(5, cpu.getSocket());
            stmt.setInt(6, cpu.getCache());

            stmt.executeUpdate();
        }
    }

    protected void doUpdate(CPU cpu) throws SQLException {
        String sql = "UPDATE CPU SET Chipset = ?, FrequenzaGHz = ?, Core = ?, Socket = ?, Cache = ? " +
                     "WHERE CpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cpu.getChipset());
            stmt.setDouble(2, cpu.getFrequenza());
            stmt.setInt(3, cpu.getNumeroCore());
            stmt.setString(4, cpu.getSocket());
            stmt.setInt(5, cpu.getCache());
            stmt.setInt(6, cpu.getId());

            stmt.executeUpdate();
        }
    }

    public void doDelete(int id) throws SQLException {
        String sql = "DELETE FROM CPU WHERE CpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    protected CPU doRetriveById(int id) throws SQLException {
        String sql = "SELECT * FROM CPU WHERE CpuID = ?";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    CPU cpu = new CPU();
                    cpu.setId(id); // derivato dal parametro
                    cpu.setChipset(rs.getString("Chipset"));
                    cpu.setFrequenza(rs.getDouble("FrequenzaGHz"));
                    cpu.setNumeroCore(rs.getInt("Core"));
                    cpu.setSocket(rs.getString("Socket"));
                    cpu.setCache(rs.getInt("Cache"));
                    return cpu;
                }
            }
        }
        return null;
    }

    public List<CPU> doRetriveAll() throws SQLException {
        List<CPU> cpus = new ArrayList<>();
        String sql = "SELECT * FROM CPU";

        try (Connection conn = ConPool.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CPU cpu = new CPU();
                cpu.setId(rs.getInt("CpuID"));
                cpu.setChipset(rs.getString("Chipset"));
                cpu.setFrequenza(rs.getDouble("FrequenzaGHz"));
                cpu.setNumeroCore(rs.getInt("Core"));
                cpu.setSocket(rs.getString("Socket"));
                cpu.setCache(rs.getInt("Cache"));
                cpus.add(cpu);
            }
        }
        return cpus;
    }
}
