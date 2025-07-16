package model.dao;

import model.bean.Prodotto;
import util.ConPool;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdottoDAO {

    private Prodotto extractFromResultSet(ResultSet rs) throws SQLException {
        Prodotto prodotto = new Prodotto();
        prodotto.setProdottoID(rs.getInt("ProdottoID"));
        prodotto.setNome(rs.getString("Nome"));
        prodotto.setDescrizione(rs.getString("Descrizione"));
        prodotto.setPrezzo(rs.getDouble("Prezzo"));
        prodotto.setMarca(rs.getString("Marca"));
        prodotto.setQuantita(rs.getInt("Quantita"));
        prodotto.setSconto(rs.getDouble("Sconto"));
        prodotto.setImmaginePath(rs.getString("ImmaginePath"));
        prodotto.setCategoriaProdotto(model.bean.Prodotto.CategoriaProdotto.valueOf(rs.getString("CategoriaProdotto").trim()));
        return prodotto;
    }

    public List<Prodotto> doRetrieveAll() {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Prodotto");
            ResultSet rs = ps.executeQuery();
            List<Prodotto> list = new ArrayList<>();
            while (rs.next()) {
                list.add(extractFromResultSet(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Prodotto doRetrieveById(int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM Prodotto WHERE ProdottoID=?");
            ps.setInt(1, prodottoID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extractFromResultSet(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doSave(Prodotto prodotto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Prodotto (Nome, Descrizione, Prezzo, Marca, Quantita, Sconto, ImmaginePath, CategoriaProdotto) VALUES(?, ?, ?, ?, ?, ?, ?, ?)",
                    Statement.RETURN_GENERATED_KEYS
            );
            ps.setObject(1, prodotto.getNome());
            ps.setObject(2, prodotto.getDescrizione());
            ps.setObject(3, prodotto.getPrezzo());
            ps.setObject(4, prodotto.getMarca());
            ps.setObject(5, prodotto.getQuantita());
            ps.setObject(6, prodotto.getSconto());
            ps.setObject(7, prodotto.getImmaginePath());
            ps.setObject(8, prodotto.getCategoriaProdotto().name());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("INSERT error.");
            }
            ResultSet rs = ps.getGeneratedKeys();
            rs.next();
            prodotto.setProdottoID(rs.getInt(1));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doUpdate(Prodotto prodotto) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "UPDATE Prodotto SET Nome=?, Descrizione=?, Prezzo=?, Marca=?, Quantita=?, Sconto=?, ImmaginePath=?, CategoriaProdotto=? WHERE ProdottoID = ?"
            );
            ps.setObject(1, prodotto.getNome());
            ps.setObject(2, prodotto.getDescrizione());
            ps.setObject(3, prodotto.getPrezzo());
            ps.setObject(4, prodotto.getMarca());
            ps.setObject(5, prodotto.getQuantita());
            ps.setObject(6, prodotto.getSconto());
            ps.setObject(7, prodotto.getImmaginePath());
            ps.setObject(8, prodotto.getCategoriaProdotto().name());
            ps.setObject(9, prodotto.getProdottoID());

            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("UPDATE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void doDelete(int prodottoID) {
        try (Connection con = ConPool.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM Prodotto WHERE ProdottoID=?");
            ps.setInt(1, prodottoID);
            if (ps.executeUpdate() != 1) {
                throw new RuntimeException("DELETE error.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
