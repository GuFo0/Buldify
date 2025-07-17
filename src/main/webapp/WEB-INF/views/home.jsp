<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Configuratore PC</title>
    <%-- Il link al CSS rimane qui --%>
    <link rel="stylesheet" href="style.css" />
</head>
<body>

<%-- Header dall'HTML originale ciao guglie--%>
<header class="top-bar">
    <a href="index.html" class="brand-name">NOME</a>
    <div class="top-icons">
        <a href="carello.html"><img src="cart-icon.svg" alt="Carrello" class="icon"></a>
        <a href="login.html"><img src="user-icon.svg" alt="Profilo" class="icon"></a>
        <div class="logo-box">LOGO</div>
    </div>
</header>

<%-- Barra di navigazione dall'HTML originale --%>
<nav class="main-nav">
    <a href="index.html" class="nav-btn active">Home</a>
    <a href="configuratore.html" class="nav-btn">Configuratore</a>
    <a href="configurazioni.html" class="nav-btn">Configurazioni</a>
    <a href="articoli.html" class="nav-btn">Componenti</a>
    <a href="offer.html" class="nav-btn">Offerte</a>
    <a href="assistenza.html" class="nav-btn">Assistenza</a>
</nav>

<main class="main-content">
    <%-- Contenuto dinamico dalla JSP originale --%>
    <h1>Benvenuto su Buildify!</h1>
    <p>Il posto migliore per trovare componenti e costruire il PC dei tuoi sogni.</p>

    <h2>Prodotti in Evidenza</h2>
    <div class="product-grid">
        <%
            // Logica Java per visualizzare i prodotti
            List<Prodotto> featuredProducts = (List<Prodotto>) request.getAttribute("featuredProducts");
            NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
            if (featuredProducts != null && !featuredProducts.isEmpty()) {
                for (Prodotto product : featuredProducts) {
        %>
        <div class="product-card">
            <a href="product-details?id=<%= product.getProdottoID() %>">
                <%-- Percorso immagine corretto usando JSTL/EL se possibile, altrimenti questo va bene --%>
                <img src="${pageContext.request.contextPath}/static/<%= product.getImmaginePath() %>" alt="<%= product.getNome() %>">
                <h3><%= product.getNome() %></h3>
            </a>
            <p class="price"><%= currencyFormatter.format(product.getPrezzo()) %></p>
        </div>
        <%
            }
        } else {
        %>
        <p>Nessun prodotto in evidenza al momento.</p>
        <%
            }
        %>
    </div>
</main>

<%--
    Ho rimosso gli include a header.jspf e footer.jspf perché l'header è stato inserito
    staticamente dall'HTML. Se hai un footer comune, puoi inserire qui la riga:
    <%@ include file="footer.jspf" %>
    Altrimenti, puoi aggiungere un tag <footer> statico.
--%>
<footer class="main-footer">
    <p>&copy; 2025 NOME AZIENDA - Tutti i diritti riservati.</p>
</footer>

</body>
</html>