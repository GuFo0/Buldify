<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<style>
    .cart-container {
        max-width: 1200px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .cart-header {
        margin-bottom: 2rem;
        text-align: center;
    }

    .cart-title {
        font-size: 2.5rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 1rem;
    }

    .empty-cart {
        text-align: center;
        padding: 3rem;
        background: var(--bg-card);
        border-radius: 12px;
        border: 1px dashed var(--violet-500);
        color: var(--text-secondary);
    }

    .cart-items {
        display: flex;
        flex-direction: column;
        gap: 20px;
        margin-bottom: 2rem;
    }

    .cart-item {
        display: flex;
        background: var(--bg-card);
        border-radius: 12px;
        overflow: hidden;
        border: 1px solid var(--border-color);
        transition: all 0.3s ease;
    }

    .cart-item:hover {
        border-color: var(--violet-500);
        box-shadow: 0 8px 20px rgba(138, 43, 226, 0.1);
    }

    .item-image {
        width: 180px;
        display: flex;
        align-items: center;
        justify-content: center;
        background: linear-gradient(45deg, var(--gray-800), var(--gray-850));
        padding: 15px;
    }

    .item-image img {
        max-width: 100%;
        max-height: 140px;
        object-fit: contain;
    }

    .item-details {
        flex: 1;
        padding: 20px;
        display: flex;
        flex-direction: column;
    }

    .item-name {
        font-size: 1.2rem;
        font-weight: 600;
        margin-bottom: 10px;
        color: var(--text-primary);
    }

    .item-price {
        color: var(--violet-300);
        font-weight: 500;
        margin-bottom: 15px;
    }

    .item-actions {
        display: flex;
        align-items: center;
        gap: 15px;
        margin-top: auto;
    }

    .quantity-form {
        display: flex;
        align-items: center;
        gap: 10px;
    }

    .quantity-input {
        width: 70px;
        padding: 8px 12px;
        border-radius: 8px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        text-align: center;
    }

    .update-btn {
        padding: 8px 16px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 8px;
        font-weight: 500;
        cursor: pointer;
        transition: all 0.3s;
    }

    .update-btn:hover {
        background: var(--violet-500);
    }

    .remove-btn {
        padding: 8px 16px;
        background: rgba(220, 53, 69, 0.2);
        color: #dc3545;
        border: 1px solid rgba(220, 53, 69, 0.5);
        border-radius: 8px;
        font-weight: 500;
        cursor: pointer;
        transition: all 0.3s;
    }

    .remove-btn:hover {
        background: rgba(220, 53, 69, 0.3);
    }

    .item-subtotal {
        width: 200px;
        padding: 20px;
        display: flex;
        flex-direction: column;
        justify-content: center;
        align-items: flex-end;
        background: rgba(138, 43, 226, 0.05);
        border-left: 1px solid var(--border-color);
    }

    .subtotal-label {
        color: var(--text-secondary);
        font-size: 0.9rem;
        margin-bottom: 5px;
    }

    .subtotal-value {
        font-size: 1.3rem;
        font-weight: 700;
        color: var(--violet-300);
    }

    .cart-summary {
        background: var(--bg-card);
        border-radius: 12px;
        padding: 25px;
        border: 1px solid var(--border-color);
    }

    .summary-row {
        display: flex;
        justify-content: space-between;
        padding: 12px 0;
        border-bottom: 1px solid var(--border-color);
    }

    .summary-row:last-child {
        border-bottom: none;
    }

    .summary-label {
        color: var(--text-secondary);
    }

    .summary-value {
        font-weight: 600;
    }

    .grand-total {
        font-size: 1.4rem;
        color: var(--violet-300);
    }

    .checkout-btn {
        display: block;
        width: 100%;
        padding: 16px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        margin-top: 25px;
        text-align: center;
        text-decoration: none;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .checkout-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    @media (max-width: 768px) {
        .cart-item {
            flex-direction: column;
        }

        .item-image {
            width: 100%;
            height: 180px;
        }

        .item-subtotal {
            width: 100%;
            border-left: none;
            border-top: 1px solid var(--border-color);
            align-items: center;
        }

        .item-actions {
            flex-wrap: wrap;
        }
    }
</style>

<div class="cart-container">
    <div class="cart-header">
        <h1 class="cart-title">Il Tuo Carrello</h1>
        <p>Rivedi e gestisci i prodotti nel tuo carrello</p>
    </div>

    <%-- Check if the cart is empty --%>
    <c:if test="${empty detailedCart}">
        <div class="empty-cart">
            <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" style="margin-bottom: 1.5rem;">
                <circle cx="9" cy="21" r="1"></circle>
                <circle cx="20" cy="21" r="1"></circle>
                <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
            </svg>
            <h3>Il tuo carrello è vuoto</h3>
            <p>Sembra che tu non abbia ancora aggiunto prodotti al carrello</p>
            <a href="${pageContext.request.contextPath}/products" class="checkout-btn" style="margin-top: 1.5rem; max-width: 300px; margin-left: auto; margin-right: auto;">
                Esplora i prodotti
            </a>
        </div>
    </c:if>

    <%-- If the cart is not empty, display the items --%>
    <c:if test="${not empty detailedCart}">
        <div class="cart-items">
                <%-- Loop through each entry in the detailedCart Map --%>
            <c:forEach items="${detailedCart}" var="entry">
                <div class="cart-item">
                    <div class="item-image">
                        <img src="${pageContext.request.contextPath}/static/${entry.value.immaginePath}"
                             alt="${entry.value.nome}">
                    </div>

                    <div class="item-details">
                        <a href="${pageContext.request.contextPath}/dettagli-prodotto?id=${entry.value.prodottoID}" class="item-name">
                                ${entry.value.nome}
                        </a>

                        <div class="item-price">
                            <fmt:formatNumber value="${entry.value.prezzo}" type="currency" currencySymbol="€" />
                        </div>

                        <div class="item-actions">
                            <form action="cart" method="post" class="quantity-form">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="productId" value="${entry.value.prodottoID}">
                                <input type="number" name="quantity" value="${entry.key.quantita}" min="1" class="quantity-input">
                                <button type="submit" class="update-btn">Aggiorna</button>
                            </form>

                            <form action="cart" method="post">
                                <input type="hidden" name="action" value="remove">
                                <input type="hidden" name="productId" value="${entry.value.prodottoID}">
                                <button type="submit" class="remove-btn">Rimuovi</button>
                            </form>
                        </div>
                    </div>

                    <div class="item-subtotal">
                        <div class="subtotal-label">Subtotale</div>
                        <div class="subtotal-value">
                            <fmt:formatNumber value="${entry.value.prezzo * entry.key.quantita}" type="currency" currencySymbol="€" />
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>

        <div class="cart-summary">
            <div class="summary-row">
                <div class="summary-label">Subtotale</div>
                <div class="summary-value">
                    <fmt:formatNumber value="${cartTotal}" type="currency" currencySymbol="€" />
                </div>
            </div>

            <div class="summary-row">
                <div class="summary-label">Spedizione</div>
                <div class="summary-value">Gratuita</div>
            </div>

            <div class="summary-row">
                <div class="summary-label">Tasse</div>
                <div class="summary-value">
                    <fmt:formatNumber value="${cartTotal * 0.22}" type="currency" currencySymbol="€" />
                </div>
            </div>

            <div class="summary-row" style="margin-top: 20px; padding-top: 20px; border-top: 2px solid var(--violet-700);">
                <div class="summary-label" style="font-size: 1.2rem;">Totale</div>
                <div class="summary-value grand-total">
                    <fmt:formatNumber value="${cartTotal * 1.22}" type="currency" currencySymbol="€" />
                </div>
            </div>

            <a href="${pageContext.request.contextPath}/checkout" class="checkout-btn">
                Procedi al Checkout
            </a>
        </div>
    </c:if>
</div>

<%@ include file="footer.jspf" %>