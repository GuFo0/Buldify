package model.dao;

import model.bean.BuildPubblica;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BuildPubblicaDAO {

    private BuildPubblica extractFromResultSet(ResultSet rs) throws SQLException {
        BuildPubblica buildPubblica = new BuildPubblica();
        buildPubblica.setBuildPubblicaID(rs.getInt("BuildPubblicaID"));
        buildPubblica.setSconto(rs.getDouble("Sconto"));
        return buildPubblica;
    }

    public List<BuildPubblica> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM BuildPubblica");
            ResultSet rs = ps.executeQuery();
            List<BuildPubblica> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public BuildPubblica doRetrieveById(int buildPubblicaID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM BuildPubblica WHERE BuildPubblicaID=?");
            ps.setInt(1, buildPubblicaID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(BuildPubblica buildPubblica) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO BuildPubblica (BuildPubblicaID, Sconto) VALUES(?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, buildPubblica.getBuildPubblicaID());
            ps.setObject(2, buildPubblica.getSconto());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(BuildPubblica buildPubblica) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE BuildPubblica SET Sconto=? WHERE BuildPubblicaID = ?"
            );
            ps.setObject(1, buildPubblica.getSconto());
            ps.setObject(2, buildPubblica.getBuildPubblicaID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int buildPubblicaID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM BuildPubblica WHERE BuildPubblicaID=?");
            ps.setInt(1, buildPubblicaID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
