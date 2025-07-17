<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<%
    Prodotto product = (Prodotto) request.getAttribute("product");
    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
%>

<div class="product-details-container">
    <div class="product-details-image">
        <img src="${pageContext.request.contextPath}/static/<%= product.getImmaginePath() %>" alt="<%= product.getNome() %>">
    </div>
    <div class="product-details-info">
        <h1><%= product.getNome() %></h1>
        <p><strong>Marca:</strong> <%= product.getMarca() %></p>
        <p><%= product.getDescrizione() %></p>
        <p class="price"><%= currencyFormatter.format(product.getPrezzo()) %></p>

        <form action="cart" method="post">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="<%= product.getProdottoID() %>">
            <label for="quantity">Quantità:</label>
            <input type="number" id="quantity" name="quantity" value="1" min="1" style="width: 60px;">
            <button type="submit">Aggiungi al Carrello</button>
        </form>
    </div>
</div>

<%@ include file="footer.jspf" %>