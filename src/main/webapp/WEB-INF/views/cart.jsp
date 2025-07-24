<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>
<style>

    .cart-container {
        max-width: 1400px;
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

    /* NUOVO: Contenitore principale per il layout a due colonne */
    .cart-layout {
        display: flex;
        align-items: flex-start;
        gap: 2rem;
    }

    /* NUOVO: Colonna sinistra per i prodotti */
    .cart-main {
        flex: 1; /* Occupa lo spazio rimanente */
    }

    .cart-items {
        display: flex;
        flex-direction: column;
        gap: 15px; /* Ridotto gap */
        margin-bottom: 2rem;
    }

    .cart-item {
        display: flex;
        gap: 15px; /* Ridotto gap */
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
        width: 120px; /* Ridotta larghezza */
        flex-shrink: 0;
        display: flex;
        align-items: center;
        justify-content: center;
        background: linear-gradient(45deg, var(--gray-800), var(--gray-850));
        padding: 10px; /* Ridotto padding */
    }

    .item-image img {
        max-width: 100%;
        max-height: 100px; /* Ridotta altezza */
        object-fit: contain;
    }

    .item-details {
        flex: 1;
        padding: 15px; /* Ridotto padding */
        display: flex;
        flex-direction: column;
    }

    .item-name {
        font-size: 1.1rem; /* Ridotto font-size */
        font-weight: 600;
        margin-bottom: 8px; /* Ridotto margin */
        color: var(--text-primary);
    }

    .item-price {
        color: var(--violet-300);
        font-weight: 500;
        margin-bottom: 12px; /* Ridotto margin */
        font-size: 1rem;
    }

    .item-actions {
        display: flex;
        align-items: center;
        gap: 15px;
        margin-top: auto;
    }

    /* NUOVO: Stili per i controlli quantità +/- */
    .quantity-control {
        display: flex;
        align-items: center;
        gap: 8px;
        background: var(--bg-secondary);
        border-radius: 8px;
        border: 1px solid var(--border-color);
    }

    .quantity-btn {
        background: transparent;
        border: none;
        color: var(--text-primary);
        font-size: 1.2rem;
        font-weight: 600;
        cursor: pointer;
        width: 35px;
        height: 35px;
        transition: background 0.2s;
    }
    .quantity-btn:hover {
        background: rgba(138, 43, 226, 0.1);
    }

    .quantity-value {
        font-weight: 500;
        min-width: 25px;
        text-align: center;
    }


    .remove-btn {
        padding: 8px 12px; /* Ridotto padding */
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
        width: 150px; /* Ridotta larghezza */
        padding: 15px; /* Ridotto padding */
        display: flex;
        flex-direction: column;
        justify-content: center;
        align-items: flex-end;
        background: rgba(138, 43, 226, 0.05);
        border-left: 1px solid var(--border-color);
    }

    .subtotal-label {
        color: var(--text-secondary);
        font-size: 0.8rem; /* Ridotto font-size */
        margin-bottom: 5px;
    }

    .subtotal-value {
        font-size: 1.2rem; /* Ridotto font-size */
        font-weight: 700;
        color: var(--violet-300);
    }

    /* NUOVO: Colonna destra per il checkout, resa "sticky" */
    .cart-sidebar {
        width: 340px;
        flex-shrink: 0;
        position: sticky;
        top: 2rem;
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

    @media (max-width: 992px) {
        .cart-layout {
            flex-direction: column;
        }
        .cart-sidebar {
            width: 100%;
            position: static; /* Rimuovi lo sticky su mobile */
        }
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
    </div>

    <div id="cart-content">
        <c:if test="${empty cartData.buildGroups && empty cartData.singleItems}">
            <div class="empty-cart">
                <p>Il tuo carrello è vuoto.</p>
            </div>
        </c:if>

        <c:if test="${not empty cartData.buildGroups || not empty cartData.singleItems}">
            <div class="cart-layout">
                    <%-- COLONNA SINISTRA: ELENCO PRODOTTI --%>
                <div class="cart-main">
                    <div class="cart-items">
                            <%-- SEZIONE BUILD --%>
                        <c:forEach items="${cartData.buildGroups}" var="buildGroup">
                            <div class="cart-item">
                                <div class="item-details" style="width: 100%;">
                                    <div class="item-name">
                                        Build: <c:out value="${buildGroup.buildInfo.nome}"/>
                                        <c:if test="${buildGroup.buildDiscountPercentage > 0}">
                                            <span style="background-color: #dc3545; color: white; padding: 2px 6px; font-size: 0.8em; border-radius: 3px; margin-left: 10px;">
                                                SCONTO ${buildGroup.buildDiscountPercentage}%
                                            </span>
                                        </c:if>
                                    </div>
                                    <div class="item-price">
                                        Subtotale Build: <fmt:formatNumber value="${buildGroup.buildSubtotal}" type="currency" currencySymbol="€"/>
                                        <c:if test="${buildGroup.buildDiscount > 0}">
                                            | Sconto Applicato: -<fmt:formatNumber value="${buildGroup.buildDiscount}" type="currency" currencySymbol="€"/>
                                        </c:if>
                                    </div>
                                    <div class="item-actions">
                                        <button class="remove-btn remove-build-btn" data-build-id="${buildGroup.buildInfo.buildID}">
                                            Rimuovi Build
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <c:forEach items="${buildGroup.components}" var="componentMap">
                                <div class="cart-item">
                                    <div class="item-image">
                                        <img src="${pageContext.request.contextPath}/static/${componentMap.prodotto.immaginePath}" alt="${componentMap.prodotto.nome}">
                                    </div>
                                    <div class="item-details">
                                        <div class="item-name"><c:out value="${componentMap.prodotto.nome}"/></div>
                                        <div class="item-price"><fmt:formatNumber value="${componentMap.prodotto.prezzo}" type="currency" currencySymbol="€"/></div>
                                    </div>
                                    <div class="item-subtotal">
                                        <div class="subtotal-label">Quantità</div>
                                        <div class="subtotal-value"><c:out value="${componentMap.carrelloItem.quantita}"/></div>
                                    </div>
                                    <div class="item-subtotal">
                                        <div class="subtotal-label">Subtotale</div>
                                        <div class="subtotal-value"><fmt:formatNumber value="${componentMap.prodotto.prezzo * componentMap.carrelloItem.quantita}" type="currency" currencySymbol="€"/></div>
                                    </div>
                                </div>
                            </c:forEach>
                        </c:forEach>

                            <%-- SEZIONE PRODOTTI SINGOLI --%>
                        <c:forEach items="${cartData.singleItems}" var="itemMap">
                            <div class="cart-item">
                                <div class="item-image">
                                    <img src="${pageContext.request.contextPath}/static/images/${itemMap.prodotto.immaginePath}" alt="${itemMap.prodotto.nome}">
                                </div>
                                <div class="item-details">
                                    <div class="item-name"><c:out value="${itemMap.prodotto.nome}"/></div>
                                    <div class="item-price"><fmt:formatNumber value="${itemMap.prodotto.prezzo}" type="currency" currencySymbol="€"/></div>
                                    <div class="item-actions">
                                            <%-- NUOVO: Controlli Quantità +/- --%>
                                        <c:choose>
                                            <c:when test="${not empty sessionScope.user}">
                                                <div class="quantity-control" data-item-id="${itemMap.carrelloItem.carrelloItemID}">
                                                    <button type="button" class="quantity-btn" data-action="decrease">-</button>
                                                    <span class="quantity-value">${itemMap.carrelloItem.quantita}</span>
                                                    <button type="button" class="quantity-btn" data-action="increase">+</button>
                                                </div>
                                            </c:when>
                                            <c:otherwise>
                                                <div class="quantity-control" data-product-id="${itemMap.prodotto.prodottoID}">
                                                    <button type="button" class="quantity-btn" data-action="decrease">-</button>
                                                    <span class="quantity-value">${itemMap.carrelloItem.quantita}</span>
                                                    <button type="button" class="quantity-btn" data-action="increase">+</button>
                                                </div>
                                            </c:otherwise>
                                        </c:choose>

                                            <%-- Pulsante Rimuovi --%>
                                        <c:choose>
                                            <c:when test="${not empty sessionScope.user}">
                                                <button class="remove-btn remove-item-btn" data-item-id="${itemMap.carrelloItem.carrelloItemID}">Rimuovi</button>
                                            </c:when>
                                            <c:otherwise>
                                                <button class="remove-btn remove-item-btn" data-product-id="${itemMap.prodotto.prodottoID}">Rimuovi</button>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                                <div class="item-subtotal">
                                    <div class="subtotal-label">Subtotale</div>
                                    <div class="subtotal-value"><fmt:formatNumber value="${itemMap.itemSubtotal}" type="currency" currencySymbol="€"/></div>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </div>

                    <%-- COLONNA DESTRA: RIEPILOGO E CHECKOUT --%>
                <div class="cart-sidebar">
                    <div class="cart-summary">
                        <div class="summary-row">
                            <span class="summary-label">Subtotale</span>
                            <span id="cart-subtotal-value" class="summary-value"><fmt:formatNumber value="${cartData.subtotal}" type="currency" currencySymbol="€"/></span>
                        </div>
                        <div class="summary-row">
                            <span class="summary-label">Sconti Totali</span>
                            <span id="cart-discount-value" class="summary-value" style="color: #28a745;">- <fmt:formatNumber value="${cartData.totalDiscount}" type="currency" currencySymbol="€"/></span>
                        </div>
                        <div class="summary-row">
                            <span class="summary-label grand-total">Totale</span>
                            <span id="cart-total-value" class="summary-value grand-total"><fmt:formatNumber value="${cartData.total}" type="currency" currencySymbol="€"/></span>
                        </div>
                        <a href="${pageContext.request.contextPath}/checkout" class="checkout-btn">Procedi al Checkout</a>
                    </div>
                </div>
            </div>
        </c:if>
    </div>
</div>

<%-- Nota: il file cart-ajax.js dovrà essere aggiornato per gestire i click sui nuovi pulsanti +/- invece dell'evento 'change' sull'input --%>
<script src="${pageContext.request.contextPath}/static/js/cart-ajax.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        initializeCartAjax('${pageContext.request.contextPath}');
    });
</script>

<%@ include file="footer.jspf" %>