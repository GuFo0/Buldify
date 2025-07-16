package model.dao;

import model.bean.Mouse;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MouseDAO {

    private Mouse extractFromResultSet(ResultSet rs) throws SQLException {
        Mouse mouse = new Mouse();
        mouse.setMouseID(rs.getInt("MouseID"));
        mouse.setTasti(rs.getInt("Tasti"));
        mouse.setDPI(rs.getInt("DPI"));
        return mouse;
    }

    public List<Mouse> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Mouse");
            ResultSet rs = ps.executeQuery();
            List<Mouse> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Mouse doRetrieveById(int mouseID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Mouse WHERE MouseID=?");
            ps.setInt(1, mouseID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Mouse mouse) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Mouse (MouseID, Tasti, DPI) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, mouse.getMouseID());
            ps.setObject(2, mouse.getTasti());
            ps.setObject(3, mouse.getDPI());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Mouse mouse) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Mouse SET Tasti=?, DPI=? WHERE MouseID = ?"
            );
            ps.setObject(1, mouse.getTasti());
            ps.setObject(2, mouse.getDPI());
            ps.setObject(3, mouse.getMouseID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int mouseID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Mouse WHERE MouseID=?");
            ps.setInt(1, mouseID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
