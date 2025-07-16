package model.dao;

import model.bean.BuildPrivata;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BuildPrivataDAO {

    private BuildPrivata extractFromResultSet(ResultSet rs) throws SQLException {
        BuildPrivata buildPrivata = new BuildPrivata();
        buildPrivata.setBuildPrivataID(rs.getInt("BuildPrivataID"));
        buildPrivata.setClienteID(rs.getInt("ClienteID"));
        return buildPrivata;
    }

    public List<BuildPrivata> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM BuildPrivata");
            ResultSet rs = ps.executeQuery();
            List<BuildPrivata> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public BuildPrivata doRetrieveById(int buildPrivataID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM BuildPrivata WHERE BuildPrivataID=?");
            ps.setInt(1, buildPrivataID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(BuildPrivata buildPrivata) {
        try (Connection con = ConPool.getConnection()) {
            // Correctly includes both PK and FK
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO BuildPrivata (BuildPrivataID, ClienteID) VALUES(?,?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setInt(1, buildPrivata.getBuildPrivataID());
            ps.setInt(2, buildPrivata.getClienteID()); // The crucial parameter

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(BuildPrivata buildPrivata) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE BuildPrivata SET ClienteID=? WHERE BuildPrivataID = ?"
            );
            ps.setObject(1, buildPrivata.getClienteID());
            ps.setObject(2, buildPrivata.getBuildPrivataID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int buildPrivataID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM BuildPrivata WHERE BuildPrivataID=?");
            ps.setInt(1, buildPrivataID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
