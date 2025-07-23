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
    Cliente user = (Cliente) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/auth");
        return;
    }
%>

    <h3>Dati personali</h3>
<ul>
    <li><strong>Nome:</strong> <%= user.getNome() %></li>
    <li><strong>Cognome:</strong> <%= user.getCognome() %></li>
    <li><strong>Email:</strong> <%= user.getEmail() %></li>
    <li><strong>Telefono:</strong> <%= user.getTelefono() %></li>
    <li><strong>Indirizzo:</strong> <%= user.getIndirizzo() %></li>
    <li><strong>CAP:</strong> <%= user.getCAP() %></li>
</ul>

<form action="<%= request.getContextPath() %>/profilo/edit" method="get">
    <button type="submit">Modifica Profilo</button>
</form>
<%
    }
%>

<%@ include file="footer.jspf" %>