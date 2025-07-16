<%@ page import="java.util.List" %>
<%@ page import= "model.viewmodel.CartItem" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<h1>Il Tuo Carrello</h1>

<%
    List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
    Double cartTotal = (Double) request.getAttribute("cartTotal");
    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);

    if (cartItems == null || cartItems.isEmpty()) {
%>
    <p>Il tuo carrello è vuoto.</p>
<%
    } else {
%>
    <table class="cart-table">
        <thead>
            <tr>
                <th colspan="2">Prodotto</th>
                <th>Prezzo</th>
                <th>Quantità</th>
                <th>Subtotale</th>
                <th>Rimuovi</th>
            </tr>
        </thead>
        <tbody>
            <% for (CartItem item : cartItems) { %>
                <tr>
                    <td><img src="${pageContext.request.contextPath}/static/images/placeholder.png" alt="<%= item.getProdotto().getNome() %>"></td>
                    <td><%= item.getProdotto().getNome() %></td>
                    <td><%= currencyFormatter.format(item.getProdotto().getPrezzo()) %></td>
                    <td>
                        <form action="cart" method="post" style="display: inline;">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="productId" value="<%= item.getProdotto().getProdottoID() %>">
                            <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" style="width: 60px;">
                            <button type="submit">Aggiorna</button>
                        </form>
                    </td>
                    <td><%= currencyFormatter.format(item.getProdotto().getPrezzo() * item.getQuantity()) %></td>
                    <td>
                        <form action="cart" method="post" style="display: inline;">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="productId" value="<%= item.getProdotto().getProdottoID() %>">
                            <button type="submit">X</button>
                        </form>
                    </td>
                </tr>
            <% } %>
        </tbody>
    </table>

    <div class="cart-total">
        <strong>Totale: <%= currencyFormatter.format(cartTotal) %></strong>
    </div>

    <div style="text-align: right; margin-top: 20px;">
        <a href="#" class="button">Procedi al Checkout</a>
    </div>
<%
    }
%>

<%@ include file="footer.jspf" %>