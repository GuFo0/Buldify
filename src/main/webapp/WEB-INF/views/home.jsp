<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<!DOCTYPE html>
<html lang="it">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Buildify - Home</title>

    <link rel="stylesheet" href="style.css" />
</head>
<body>

<header class="top-bar">
    <a href="index.html" class="brand-name">NOME</a>
    <div class="top-icons">
        <a href="carello.html" class="header-link">Carrello</a>
        <a href="login.html" class="header-link">Profilo</a>
        <div class="logo-box">LOGO</div>
    </div>
</header>

<nav class="main-nav">
    <div class="page-container">
        <a href="index.html" class="nav-btn active">Home</a>
        <a href="configuratore.html" class="nav-btn">Configuratore</a>
        <a href="configurazioni.html" class="nav-btn">Configurazioni</a>
        <a href="articoli.html" class="nav-btn">Componenti</a>
        <a href="offer.html" class="nav-btn">Offerte</a>
        <a href="assistenza.html" class="nav-btn">Assistenza</a>
    </div>
</nav>

<div class="page-container">
    <main class="main-content">

        <section class="welcome-section">
            <h1>Benvenuto su Buildify!</h1>
            <p>Il posto migliore per trovare componenti e costruire il PC dei tuoi sogni.</p>
        </section>

        <section class="featured-products-section">
            <h2>Prodotti in Evidenza</h2>

            <div class="product-grid">
                <%
                    // Logica Java per recuperare e visualizzare i prodotti
                    List<Prodotto> featuredProducts = (List<Prodotto>) request.getAttribute("featuredProducts");
                    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);

                    // Controlla se la lista di prodotti esiste e non è vuota
                    if (featuredProducts != null && !featuredProducts.isEmpty()) {
                        for (Prodotto product : featuredProducts) {
                %>
                <div class="product-card">
                    <a href="product-details?id=<%= product.getProdottoID() %>">
                        <div class="image-container">
                            <img src="${pageContext.request.contextPath}/static/<%= product.getImmaginePath() %>" alt="<%= product.getNome() %>">
                        </div>
                        <div class="product-info">
                            <h3><%= product.getNome() %></h3>
                            <p class="price"><%= currencyFormatter.format(product.getPrezzo()) %></p>
                        </div>
                    </a>
                </div>
                <%
                    }
                } else {
                    // Messaggio mostrato se non ci sono prodotti
                %>
                <p>Nessun prodotto in evidenza al momento. Torna a trovarci presto!</p>
                <%
                    }
                %>
            </div>
        </section>

    </main>
</div>

<footer class="main-footer">
    <p>&copy; 2025 NOME AZIENDA - Tutti i diritti riservati.</p>
    <div class="footer-links">
        <a href="carello.html" class="header-link">Carrello</a>
        <a href="login.html" class="header-link">Profilo</a>
        <div class="logo-box">LOGO</div>
    </div>
</footer>

<%@ include file="footer.jspf" %>
</body>
</html>