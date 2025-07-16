package model.dao;

import model.bean.Acquisto;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AcquistoDAO {

    private Acquisto extractFromResultSet(ResultSet rs) throws SQLException {
        Acquisto acquisto = new Acquisto();
        acquisto.setOrdineID(rs.getInt("OrdineID"));
        acquisto.setProdottoID(rs.getInt("ProdottoID"));
        acquisto.setQuantita(rs.getInt("Quantita"));
        acquisto.setPrezzoSingolo(rs.getDouble("PrezzoSingolo"));
        return acquisto;
    }

    public List<Acquisto> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Acquisto");
            ResultSet rs = ps.executeQuery();
            List<Acquisto> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Acquisto doRetrieveByIds(int ordineID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Acquisto WHERE OrdineID = ? AND ProdottoID = ?");
            ps.setObject(1, ordineID);
            ps.setObject(2, prodottoID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Acquisto acquisto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Acquisto (OrdineID, ProdottoID, Quantita, PrezzoSingolo) VALUES(?, ?, ?, ?)",
                    Statement.NO_GENERATED_KEYS
            );
            ps.setObject(1, acquisto.getOrdineID());
            ps.setObject(2, acquisto.getProdottoID());
            ps.setObject(3, acquisto.getQuantita());
            ps.setObject(4, acquisto.getPrezzoSingolo());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Acquisto acquisto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Acquisto SET Quantita=?, PrezzoSingolo=? WHERE OrdineID = ? AND ProdottoID = ?"
            );
            ps.setObject(1, acquisto.getQuantita());
            ps.setObject(2, acquisto.getPrezzoSingolo());
            ps.setObject(3, acquisto.getOrdineID());
            ps.setObject(4, acquisto.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int ordineID, int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Acquisto WHERE OrdineID = ? AND ProdottoID = ?");
            ps.setObject(1, ordineID);
            ps.setObject(2, prodottoID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
