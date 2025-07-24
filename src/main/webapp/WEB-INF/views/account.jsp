<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.bean.Ordine" %>
<%@ page import="model.bean.Cliente" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<%
    // --- BLOCCO UNICO DI PREPARAZIONE DATI ---
    Cliente user = (Cliente) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/auth");
        return;
    }

    List<Ordine> orders = (List<Ordine>) request.getAttribute("orders");
    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
    SimpleDateFormat dateFormatter = new SimpleDateFormat("dd/MM/yyyy HH:mm");

    // AGGIUNTA: Gestione messaggi di successo
    String success = request.getParameter("success");
    String message = null;

    if ("profile".equals(success)) {
        message = "Profilo aggiornato con successo!";
    } else if ("password".equals(success)) {
        message = "Password cambiata con successo!";
    }
%>
<body class="account-body">

<div class="account-container">
    <header class="account-header">
        <h1 class="account-title">Il Mio Account</h1>
        <p class="welcome-message">Benvenuto nel tuo pannello di controllo, <%= user.getNome() %>.</p>
    </header>

    <!-- Layout a 2 colonne per i box -->
    <div class="account-layout">

        <!-- Box Sinistro: Dati Personali -->
        <section class="account-box">
            <h2 class="section-title">Dati Personali</h2>
            <ul class="personal-data-list">
                <li><strong>Nome:</strong> <span><%= user.getNome() %></span></li>
                <li><strong>Cognome:</strong> <span><%= user.getCognome() %></span></li>
                <li><strong>Email:</strong> <span><%= user.getEmail() %></span></li>
                <li><strong>Telefono:</strong> <span><%= user.getTelefono() %></span></li>
                <li><strong>Indirizzo:</strong> <span><%= user.getIndirizzo() %></span></li>
                <li><strong>CAP:</strong> <span><%= user.getCap() %></span></li>
            </ul>
            <form action="<%= request.getContextPath() %>/account" method="get" class="edit-profile-form">
                <input type="hidden" name="action" value="edit">
                <button type="submit" class="btn">Modifica Profilo</button>
            </form>
        </section>

        <!-- Box Destro: Storico Ordini -->
        <section class="account-box">
            <h2 class="section-title">Storico Ordini</h2>

            <% if (orders == null || orders.isEmpty()) { %>
            <div class="no-orders">
                <h3>Nessun ordine</h3>
                <p>Non hai ancora effettuato acquisti.</p>
                <a href="${pageContext.request.contextPath}/products" class="btn">Vai ai Prodotti</a>
            </div>
            <% } else { %>
            <table class="orders-table">
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Data</th>
                    <th>Stato</th>
                    <th>Totale</th>
                </tr>
                </thead>
                <tbody>
                <% for (Ordine order : orders) {
                    String statoOrdine = order.getStato().toString().toLowerCase().replace(" ", "-");
                    String statusClass = "status-" + statoOrdine;
                %>
                <tr>
                    <td><span class="order-id">#<%= order.getOrdineID() %></span></td>
                    <td><%= dateFormatter.format(order.getDataOrdine()) %></td>
                    <td><span class="order-status <%= statusClass %>"><%= order.getStato() %></span></td>
                    <td><%= currencyFormatter.format(order.getTotale()) %></td>
                </tr>
                <% } %>
                </tbody>
            </table>
            <% } %>
        </section>

    </div>
</div>

<%@ include file="footer.jspf" %>
</body>