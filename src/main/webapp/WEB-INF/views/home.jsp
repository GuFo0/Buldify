<%@ page import="java.util.List" %>
<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<h1>Benvenuto su Buildify!</h1>
<p>Il posto migliore per trovare componenti e costruire il PC dei tuoi sogni.</p>

<h2>Prodotti in Evidenza</h2>
<div class="product-grid">
    <%
        List<Prodotto> featuredProducts = (List<Prodotto>) request.getAttribute("featuredProducts");
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
        if (featuredProducts != null) {
            for (Prodotto product : featuredProducts) {
    %>
        <div class="product-card">
            <a href="product-details?id=<%= product.getProdottoID() %>">
                <img src="${pageContext.request.contextPath}/static/<%= product.getImmaginePath() %>" alt="<%= product.getNome() %>">
                <h3><%= product.getNome() %></h3>
            </a>
            <p class="price"><%= currencyFormatter.format(product.getPrezzo()) %></p>
        </div>
    <%
            }
        }
    %>
</div>

<%@ include file="footer.jspf" %>