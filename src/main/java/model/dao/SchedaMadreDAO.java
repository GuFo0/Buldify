package model.dao;

import model.bean.SchedaMadre;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SchedaMadreDAO {

    private SchedaMadre extractFromResultSet(ResultSet rs) throws SQLException {
        SchedaMadre schedaMadre = new SchedaMadre();
        schedaMadre.setSchedaMadreID(rs.getInt("SchedaMadreID"));
        schedaMadre.setSocket(rs.getString("Socket"));
        schedaMadre.setFormato(rs.getString("Formato"));
        return schedaMadre;
    }

    public List<SchedaMadre> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM SchedaMadre");
            ResultSet rs = ps.executeQuery();
            List<SchedaMadre> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public SchedaMadre doRetrieveById(int schedaMadreID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM SchedaMadre WHERE SchedaMadreID=?");
            ps.setInt(1, schedaMadreID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(SchedaMadre schedaMadre) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO SchedaMadre (SchedaMadreID, Socket, Formato) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, schedaMadre.getSchedaMadreID());
            ps.setObject(2, schedaMadre.getSocket());
            ps.setObject(3, schedaMadre.getFormato());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(SchedaMadre schedaMadre) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE SchedaMadre SET Socket=?, Formato=? WHERE SchedaMadreID = ?"
            );
            ps.setObject(1, schedaMadre.getSocket());
            ps.setObject(2, schedaMadre.getFormato());
            ps.setObject(3, schedaMadre.getSchedaMadreID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int schedaMadreID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM SchedaMadre WHERE SchedaMadreID=?");
            ps.setInt(1, schedaMadreID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
