<%@ page import="model.bean.Prodotto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>
<%@ include file="header.jspf" %>

<%
    Prodotto product = (Prodotto) request.getAttribute("product");
    NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.ITALY);
%>

<style>
    .product-details-container {
        max-width: 1200px;
        margin: 3rem auto;
        padding: 0 20px;
        display: flex;
        gap: 40px;
        background: var(--bg-card);
        border-radius: 16px;
        padding: 30px;
        border: 1px solid var(--border-color);
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
    }

    .product-details-image {
        flex: 1;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(45deg, var(--gray-800), var(--gray-850));
        border-radius: 12px;
        padding: 20px;
    }

    .product-details-image img {
        max-width: 100%;
        max-height: 400px;
        object-fit: contain;
    }

    .product-details-info {
        flex: 1;
        padding: 20px;
    }

    .product-details-info h1 {
        font-size: 2.2rem;
        margin-bottom: 0.5rem;
        color: var(--text-primary);
    }

    .product-details-info p {
        color: var(--text-secondary);
        line-height: 1.7;
        margin-bottom: 1rem;
    }

    .product-details-info p strong {
        color: var(--violet-300);
    }

    .price {
        font-size: 2rem;
        font-weight: 700;
        color: var(--violet-300);
        margin: 1.5rem 0;
    }

    .product-details-info form {
        margin-top: 2rem;
    }

    .product-details-info label {
        display: block;
        margin-bottom: 8px;
        font-weight: 500;
        color: var(--text-secondary);
    }

    .quantity-selector {
        display: flex;
        align-items: center;
        gap: 5px;
        margin-bottom: 20px;
    }

    .quantity-btn {
        width: 40px;
        height: 40px;
        display: flex;
        align-items: center;
        justify-content: center;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 1.2rem;
        font-weight: bold;
        cursor: pointer;
        transition: all 0.3s;
    }

    .quantity-btn:hover {
        background: var(--violet-500);
    }

    .quantity-input {
        width: 70px;
        padding: 10px;
        border-radius: 8px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1.1rem;
        text-align: center;
        -moz-appearance: textfield;
    }

    .quantity-input::-webkit-outer-spin-button,
    .quantity-input::-webkit-inner-spin-button {
        -webkit-appearance: none;
        margin: 0;
    }

    .add-to-cart-btn {
        padding: 14px 30px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        display: inline-flex;
        align-items: center;
        gap: 10px;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .add-to-cart-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    @media (max-width: 768px) {
        .product-details-container {
            flex-direction: column;
        }
    }
</style>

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