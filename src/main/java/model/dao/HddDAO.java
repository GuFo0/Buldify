package model.dao;

import model.bean.Hdd;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HddDAO {

    private Hdd extractFromResultSet(ResultSet rs) throws SQLException {
        Hdd hdd = new Hdd();
        hdd.setHddID(rs.getInt("HddID"));
        hdd.setRpm(rs.getInt("Rpm"));
        return hdd;
    }

    public List<Hdd> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM HDD");
            ResultSet rs = ps.executeQuery();
            List<Hdd> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Hdd doRetrieveById(int hddID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM HDD WHERE HddID=?");
            ps.setInt(1, hddID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Hdd hdd) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO HDD (HddID, Rpm) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, hdd.getHddID());
            ps.setObject(2, hdd.getRpm());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Hdd hdd) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE HDD SET Rpm=? WHERE HddID = ?"
            );
            ps.setObject(1, hdd.getRpm());
            ps.setObject(2, hdd.getHddID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int hddID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM HDD WHERE HddID=?");
            ps.setInt(1, hddID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
