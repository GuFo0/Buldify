package model.dao;

import model.bean.CasePc;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CasePcDAO {

    private CasePc extractFromResultSet(ResultSet rs) throws SQLException {
        CasePc casePc = new CasePc();
        casePc.setCasePcID(rs.getInt("CasePcID"));
        casePc.setFormato(rs.getString("Formato"));
        casePc.setIsRGB(rs.getBoolean("isRGB"));
        return casePc;
    }

    public List<CasePc> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM CasePC");
            ResultSet rs = ps.executeQuery();
            List<CasePc> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CasePc doRetrieveById(int casePcID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM CasePC WHERE CasePcID=?");
            ps.setInt(1, casePcID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(CasePc casePc) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO CasePC (CasePcID, Formato, isRGB) VALUES(?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, casePc.getCasePcID());
            ps.setObject(2, casePc.getFormato());
            ps.setObject(3, casePc.isIsRGB());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(CasePc casePc) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE CasePC SET Formato=?, isRGB=? WHERE CasePcID = ?"
            );
            ps.setObject(1, casePc.getFormato());
            ps.setObject(2, casePc.isIsRGB());
            ps.setObject(3, casePc.getCasePcID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int casePcID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM CasePC WHERE CasePcID=?");
            ps.setInt(1, casePcID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
