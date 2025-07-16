package model.dao;

import model.bean.Cpu;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CpuDAO {

    private Cpu extractFromResultSet(ResultSet rs) throws SQLException {
        Cpu cpu = new Cpu();
        cpu.setCpuID(rs.getInt("CpuID"));
        cpu.setChipset(rs.getString("Chipset"));
        cpu.setFrequenzaGHz(rs.getFloat("FrequenzaGHz"));
        cpu.setCore(rs.getInt("Core"));
        cpu.setSocket(rs.getString("Socket"));
        cpu.setCache(rs.getInt("Cache"));
        return cpu;
    }

    public List<Cpu> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM CPU");
            ResultSet rs = ps.executeQuery();
            List<Cpu> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Cpu doRetrieveById(int cpuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM CPU WHERE CpuID=?");
            ps.setInt(1, cpuID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Cpu cpu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO CPU (CpuID, Chipset, FrequenzaGHz, Core, Socket, Cache) VALUES(?, ?, ?, ?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, cpu.getCpuID());
            ps.setObject(2, cpu.getChipset());
            ps.setObject(3, cpu.getFrequenzaGHz());
            ps.setObject(4, cpu.getCore());
            ps.setObject(5, cpu.getSocket());
            ps.setObject(6, cpu.getCache());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Cpu cpu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE CPU SET Chipset=?, FrequenzaGHz=?, Core=?, Socket=?, Cache=? WHERE CpuID = ?"
            );
            ps.setObject(1, cpu.getChipset());
            ps.setObject(2, cpu.getFrequenzaGHz());
            ps.setObject(3, cpu.getCore());
            ps.setObject(4, cpu.getSocket());
            ps.setObject(5, cpu.getCache());
            ps.setObject(6, cpu.getCpuID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int cpuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM CPU WHERE CpuID=?");
            ps.setInt(1, cpuID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
