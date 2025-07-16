package model.viewmodel;

import model.bean.Prodotto;

public class CartItem {
    private Prodotto prodotto;
    private int quantity;

    public CartItem(Prodotto prodotto, int quantity) {
        this.prodotto = prodotto;
        this.quantity = quantity;
    }

    public Prodotto getProdotto() { return prodotto; }
    public int getQuantity() { return quantity; }
}