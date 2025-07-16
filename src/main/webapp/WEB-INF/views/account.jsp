<%@ page import="java.util.List" %>
<%@ page import="model.bean.Ordine" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<h1>Il Mio Account</h1>
<p>Benvenuto nel tuo pannello di controllo, <%= ((model.bean.Cliente) session.getAttribute("user")).getNome() %>.</p>

<h2>Storico Ordini</h2>

<%
    List<Ordine> orders = (List<Ordine>) request.getAttribute("orders");
    if (orders == null || orders.isEmpty()) {
%>
    <p>Non hai ancora effettuato ordini.</p>
<%
    } else {
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
        SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");
%>
    <table class="cart-table">
        <thead>
            <tr>
                <th>ID Ordine</th>
                <th>Data</th>
                <th>Stato</th>
                <th>Totale</th>
            </tr>
        </thead>
        <tbody>
            <% for (Ordine order : orders) { %>
                <tr>
                    <td>#<%= order.getOrdineID() %></td>
                    <td><%= dateFormatter.format(order.getDataOrdine()) %></td>
                    <td><%= order.getStato() %></td>
                    <td><%= currencyFormatter.format(order.getTotale()) %></td>
                </tr>
            <% } %>
        </tbody>
    </table>
<%
    }
%>

<%@ include file="footer.jspf" %>