package model.dao;

import model.bean.Gpu;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GpuDAO {

    private Gpu extractFromResultSet(ResultSet rs) throws SQLException {
        Gpu gpu = new Gpu();
        gpu.setGpuID(rs.getInt("GpuID"));
        gpu.setVramGB(rs.getInt("VramGB"));
        gpu.setNumeroCore(rs.getInt("NumeroCore"));
        return gpu;
    }

    public List<Gpu> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM GPU");
            ResultSet rs = ps.executeQuery();
            List<Gpu> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Gpu doRetrieveById(int gpuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM GPU WHERE GpuID=?");
            ps.setInt(1, gpuID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Gpu gpu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO GPU (GpuID, VramGB, NumeroCore) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, gpu.getGpuID());
            ps.setObject(2, gpu.getVramGB());
            ps.setObject(3, gpu.getNumeroCore());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Gpu gpu) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE GPU SET VramGB=?, NumeroCore=? WHERE GpuID = ?"
            );
            ps.setObject(1, gpu.getVramGB());
            ps.setObject(2, gpu.getNumeroCore());
            ps.setObject(3, gpu.getGpuID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int gpuID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM GPU WHERE GpuID=?");
            ps.setInt(1, gpuID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
