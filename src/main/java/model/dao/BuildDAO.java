package model.dao;

import model.bean.Build;
import model.bean.Costruzione;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BuildDAO {

    private Build extractFromResultSet(ResultSet rs) throws SQLException {
        Build build = new Build();
        build.setBuildID(rs.getInt("BuildID"));
        build.setNome(rs.getString("Nome"));
        return build;
    }

    public List<Build> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Build");
            ResultSet rs = ps.executeQuery();
            List<Build> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Build doRetrieveById(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Build WHERE BuildID=?");
            ps.setInt(1, buildID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Build build) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Build (Nome) VALUES(?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setObject(1, build.getNome());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            build.setBuildID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Build build) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Build SET Nome=? WHERE BuildID = ?"
            );
            ps.setObject(1, build.getNome());
            ps.setObject(2, build.getBuildID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int buildID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Build WHERE BuildID=?");
            ps.setInt(1, buildID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Retrieves builds (both public and private) along with their full component details.
     * This is a complex query that joins almost every table.
     *
     * @return A Map where the key is the Build object and the value is its corresponding Costruzione object.
     */
    public Map<Build, Costruzione> doRetrieveAllWithComponents() {
        Map<Build, Costruzione> buildMap = new LinkedHashMap<>();
        String query = "SELECT b.*, c.* FROM Build b JOIN Costruzione c ON b.BuildID = c.BuildID";

        try (Connection con = ConPool.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            BuildDAO buildDAO = new BuildDAO();
            CostruzioneDAO costruzioneDAO = new CostruzioneDAO();

            while (rs.next()) {
                Build build = buildDAO.extractFromResultSet(rs); // Assuming you create this helper
                Costruzione costruzione = costruzioneDAO.extractFromResultSet(rs); // Uses your existing helper
                buildMap.put(build, costruzione);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return buildMap;
    }

}
