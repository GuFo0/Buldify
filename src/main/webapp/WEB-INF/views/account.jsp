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

<style>
    /* --- Stile "Buildify" per la pagina Account --- */

    :root {
        --bg-dark: #121212;
        --bg-card: #1e1e1e;
        --border-color: #2d2d2d;
        --primary-purple: #8e44ad;
        --light-purple: #9b59b6;
        --text-primary: #ecf0f1;
        --text-secondary: #bdc3c7;
        --font-family: 'Poppins', sans-serif;
    }

    .account-body {
        background-color: var(--bg-dark);
        color: var(--text-primary);
        font-family: var(--font-family);
    }

    .account-container {
        max-width: 1200px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .account-header {
        text-align: center;
        margin-bottom: 3rem;
    }

    .account-title {
        font-size: 2.5rem;
        color: var(--primary-purple);
        font-weight: 700;
        margin-bottom: 0.5rem;
    }

    .welcome-message {
        color: var(--text-secondary);
        font-size: 1.2rem;
    }

    /* --- NUOVA STRUTTURA A 2 COLONNE --- */
    .account-layout {
        display: grid;
        /* Definisce due colonne di uguale larghezza */
        grid-template-columns: 1fr 1fr;
        gap: 30px; /* Spazio tra le due colonne */
    }

    /* Stile per ciascun box (Dati e Ordini) */
    .account-box {
        background: var(--bg-card);
        border-radius: 12px;
        padding: 30px;
        border: 1px solid var(--border-color);
        display: flex;
        flex-direction: column;
    }

    .section-title {
        font-size: 1.8rem;
        color: var(--primary-purple);
        font-weight: 600;
        margin-top: 0;
        margin-bottom: 1.5rem;
        padding-bottom: 10px;
        border-bottom: 2px solid var(--border-color);
    }

    /* Stile per la tabella degli ordini */
    .orders-table {
        width: 100%;
        border-collapse: collapse;
    }

    .orders-table th {
        text-align: left;
        padding: 15px;
        color: var(--light-purple);
        border-bottom: 2px solid var(--border-color);
        font-size: 0.9rem;
        text-transform: uppercase;
        letter-spacing: 1px;
    }

    .orders-table td {
        padding: 15px;
        border-bottom: 1px solid var(--border-color);
        color: var(--text-secondary);
    }

    .orders-table tr:last-child td {
        border-bottom: none;
    }

    .order-id {
        color: var(--light-purple);
        font-weight: 600;
    }

    .order-status {
        display: inline-block;
        padding: 5px 12px;
        border-radius: 20px;
        font-size: 0.85rem;
        font-weight: 600;
        text-transform: capitalize;
    }

    .status-in-elaborazione { background: rgba(243, 156, 18, 0.2); color: #f39c12; }
    .status-spedito { background: rgba(52, 152, 219, 0.2); color: #3498db; }
    .status-consegnato { background: rgba(46, 204, 113, 0.2); color: #2ecc71; }
    .status-cancellato { background: rgba(231, 76, 60, 0.2); color: #e74c3c; }

    /* Stile per i dati personali */
    .personal-data-list {
        list-style: none;
        padding: 0;
        margin: 0;
        flex-grow: 1; /* Fa in modo che la lista occupi lo spazio disponibile */
    }

    .personal-data-list li {
        padding: 14px 5px;
        border-bottom: 1px solid var(--border-color);
        display: flex;
        justify-content: space-between;
        align-items: center;
        font-size: 1rem;
    }
    .personal-data-list li:last-child {
        border-bottom: none;
    }
    .personal-data-list strong {
        color: var(--text-primary);
        font-weight: 600;
        margin-right: 15px;
    }
    .personal-data-list span {
        color: var(--text-secondary);
        text-align: right;
    }

    /* Stile per i bottoni */
    .btn {
        display: inline-block;
        font-weight: 600;
        color: #fff;
        text-align: center;
        cursor: pointer;
        background-color: var(--primary-purple);
        border: 1px solid var(--primary-purple);
        padding: 10px 24px;
        font-size: 1rem;
        border-radius: 8px;
        text-decoration: none;
        transition: all 0.3s ease;
    }

    .btn:hover {
        background-color: var(--light-purple);
        border-color: var(--light-purple);
        transform: translateY(-2px);
    }

    .edit-profile-form {
        margin-top: 2rem;
        text-align: right;
    }

    /* Box per quando non ci sono ordini */
    .no-orders {
        text-align: center;
        padding: 3rem;
        margin-top: 1rem;
        border-radius: 12px;
        border: 2px dashed var(--border-color);
        height: 100%;
        display: flex;
        flex-direction: column;
        justify-content: center;
        align-items: center;
    }
    .no-orders h3 {
        color: var(--primary-purple);
        font-size: 1.5rem;
    }

    /* --- RESPONSIVE DESIGN --- */
    @media (max-width: 992px) {
        .account-layout {
            /* Su schermi piccoli, passa a una singola colonna */
            grid-template-columns: 1fr;
        }
    }
</style>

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