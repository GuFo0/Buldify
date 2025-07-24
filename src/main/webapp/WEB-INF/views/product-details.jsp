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
            <label for="quantity">Quantit&agrave;:</label>
            <div class="quantity-selector">
                <button type="button" class="quantity-btn minus">-</button>
                <input type="number" id="quantity" name="quantity" value="1" min="1" class="quantity-input">
                <button type="button" class="quantity-btn plus">+</button>
            </div>
            <button type="submit" class="add-to-cart-btn">Aggiungi al Carrello</button>
        </form>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const quantityInput = document.getElementById('quantity');
        const minusBtn = document.querySelector('.quantity-btn.minus');
        const plusBtn = document.querySelector('.quantity-btn.plus');

        minusBtn.addEventListener('click', function() {
            let currentValue = parseInt(quantityInput.value);
            if (currentValue > 1) {
                quantityInput.value = currentValue - 1;
            }
        });

        plusBtn.addEventListener('click', function() {
            let currentValue = parseInt(quantityInput.value);
            quantityInput.value = currentValue + 1;
        });
    });
</script>

<%@ include file="footer.jspf" %>