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
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css" />
    <style>
        /* Stili temporanei da spostare in CSS */
        .hero-section {
            padding: 5rem 0;
            background: linear-gradient(135deg, var(--violet-700), var(--violet-900));
            text-align: center;
            margin-bottom: 3rem;
            border-radius: 0 0 20px 20px;
        }

        .hero-section h1 {
            font-size: 3.5rem;
            margin-bottom: 1rem;
            color: white;
        }

        .hero-section p {
            font-size: 1.5rem;
            color: var(--text-secondary);
            max-width: 800px;
            margin: 0 auto;
        }

        .no-products-message {
            grid-column: 1 / -1;
            text-align: center;
            padding: 3rem;
            background: var(--bg-card);
            border-radius: 12px;
            border: 1px dashed var(--violet-500);
            color: var(--text-secondary);
        }
    </style>
</head>
<body>
<div class="page-container">
    <!-- Sezione Hero con effetto gradiente -->
    <section class="hero-section">
        <div class="welcome-content">
            <h1 class="glow">Benvenuto su Buildify!</h1>
            <p>Il posto migliore per trovare componenti e costruire il PC dei tuoi sogni.</p>
            <div class="hero-cta" style="margin-top: 2rem;">
                <a href="#featured-products" class="btn">Scopri i prodotti</a>
                <a href="${pageContext.request.contextPath}/catalogo" class="btn btn-outline">Esplora catalogo</a>
            </div>
        </div>
    </section>

    <main class="main-content">
        <!-- Sezione Prodotti in Evidenza -->
        <section id="featured-products" class="featured-products-section">
            <div class="section-header">
                <h2 class="section-title">Prodotti in Evidenza</h2>
                <a href="${pageContext.request.contextPath}/catalogo" class="btn btn-outline">Vedi tutti</a>
            </div>

            <div class="product-grid">
                <%
                    List<Prodotto> featuredProducts = (List<Prodotto>) request.getAttribute("featuredProducts");
                    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);

                    if (featuredProducts != null && !featuredProducts.isEmpty()) {
                        for (Prodotto product : featuredProducts) {
                %>
                <div class="product-card">
                    <!-- Badge "In Evidenza" -->
                    <span class="product-badge">IN EVIDENZA</span>

                    <a href="${pageContext.request.contextPath}/product-details?id=<%= product.getProdottoID() %>">
                        <div class="product-image">
                            <img src="${pageContext.request.contextPath}/static/<%= product.getImmaginePath() %>"
                                 alt="<%= product.getNome() %>"
                                 loading="lazy">
                        </div>
                        <div class="product-info">
                            <h3 class="product-title"><%= product.getNome() %></h3>
                            <div class="product-price">
                                <span class="price"><%= currencyFormatter.format(product.getPrezzo()) %></span>
                                <span class="btn" style="padding: 8px 16px; font-size: 0.9rem;">Dettagli</span>
                            </div>
                        </div>
                    </a>
                </div>
                <%
                    }
                } else {
                %>
                <div class="no-products-message">
                    <svg xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" style="margin-bottom: 1rem;">
                        <circle cx="12" cy="12" r="10"></circle>
                        <line x1="12" y1="8" x2="12" y2="12"></line>
                        <line x1="12" y1="16" x2="12.01" y2="16"></line>
                    </svg>
                    <h3>Nessun prodotto in evidenza</h3>
                    <p>Al momento non ci sono prodotti in evidenza. Torna a trovarci presto!</p>
                </div>
                <%
                    }
                %>
            </div>
        </section>
    </main>
</div>
<%@ include file="footer.jspf" %>
</body>
</html>