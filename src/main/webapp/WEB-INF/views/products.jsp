<%@ page import="java.util.List" %>
<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<h1>Tutti i Prodotti</h1>

<div class="product-grid">
    <%
        List<Prodotto> products = (List<Prodotto>) request.getAttribute("products");
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
        if (products != null) {
            for (Prodotto product : products) {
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