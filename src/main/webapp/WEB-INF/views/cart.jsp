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
    <h1>Il Tuo Carrello</h1>

    <div id="cart-content">
        <c:if test="${empty cartData.buildGroups && empty cartData.singleItems}">
            <p>Il tuo carrello è vuoto.</p>
        </c:if>

        <c:if test="${not empty cartData.buildGroups || not empty cartData.singleItems}">
            <table class="cart-table">
                    <%-- SEZIONE BUILD --%>
                <c:forEach items="${cartData.buildGroups}" var="buildGroup">
                    <tr style="background-color: #f0f8ff;">
                        <th colspan="5">
                            Build: <c:out value="${buildGroup.buildInfo.nome}"/>

                                <%-- Mostra lo sconto solo se è presente --%>
                            <c:if test="${buildGroup.buildDiscountPercentage > 0}">
                                <span style="background-color: #dc3545; color: white; padding: 2px 6px; font-size: 0.8em; border-radius: 3px; margin-left: 10px;">
                                    SCONTO ${buildGroup.buildDiscountPercentage}%
                                </span>
                            </c:if>

                            <br>
                            <small>
                                Subtotale Build: <fmt:formatNumber value="${buildGroup.buildSubtotal}" type="currency"
                                                                   currencySymbol="€"/>
                                <c:if test="${buildGroup.buildDiscount > 0}">
                                    | Sconto Applicato: -<fmt:formatNumber value="${buildGroup.buildDiscount}"
                                                                           type="currency" currencySymbol="€"/>
                                </c:if>
                            </small>
                        </th>
                        <th style="text-align: right;">
                            <button class="remove-build-btn" data-build-id="${buildGroup.buildInfo.buildID}"
                                    style="background-color: #dc3545; color: white; border: none; padding: 5px 10px; cursor: pointer;">
                                Rimuovi Build
                            </button>
                        </th>
                    </tr>
                    <%-- Il ciclo forEach per i componenti rimane invariato --%>
                    <c:forEach items="${buildGroup.components}" var="componentMap">
                        <tr>
                            <td><img
                                    src="${pageContext.request.contextPath}/static/${componentMap.prodotto.immaginePath}"
                                    alt="${componentMap.prodotto.nome}"></td>
                            <td><c:out value="${componentMap.prodotto.nome}"/></td>
                            <td><fmt:formatNumber value="${componentMap.prodotto.prezzo}" type="currency"
                                                  currencySymbol="€"/></td>
                            <td><c:out value="${componentMap.carrelloItem.quantita}"/></td>
                            <td><fmt:formatNumber
                                    value="${componentMap.prodotto.prezzo * componentMap.carrelloItem.quantita}"
                                    type="currency" currencySymbol="€"/></td>
                            <td></td>
                        </tr>
                    </c:forEach>
                </c:forEach>

                    <%-- SEZIONE PRODOTTI SINGOLI --%>
                <c:forEach items="${cartData.singleItems}" var="itemMap">
                    <tr>
                        <td><img src="${pageContext.request.contextPath}/static/images/${itemMap.prodotto.immaginePath}"
                                 alt="${itemMap.prodotto.nome}"></td>
                        <td><c:out value="${itemMap.prodotto.nome}"/></td>
                        <td><fmt:formatNumber value="${itemMap.prodotto.prezzo}" type="currency"
                                              currencySymbol="€"/></td>
                        <td>
                                <%-- Logica di scelta per l'input della quantità --%>
                            <c:choose>
                                <c:when test="${not empty sessionScope.user}">
                                    <%-- Utente Loggato --%>
                                    <input type="number" class="quantity-input"
                                           data-item-id="${itemMap.carrelloItem.carrelloItemID}"
                                           value="${itemMap.carrelloItem.quantita}" min="1" style="width: 60px;">
                                </c:when>
                                <c:otherwise>
                                    <%-- Utente Guest --%>
                                    <input type="number" class="quantity-input"
                                           data-product-id="${itemMap.prodotto.prodottoID}"
                                           value="${itemMap.carrelloItem.quantita}" min="1" style="width: 60px;">
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td><fmt:formatNumber value="${itemMap.itemSubtotal}" type="currency" currencySymbol="€"/></td>
                        <td>
                                <%-- Logica di scelta per il pulsante di rimozione --%>
                            <c:choose>
                                <c:when test="${not empty sessionScope.user}">
                                    <%-- Utente Loggato --%>
                                    <button class="remove-item-btn"
                                            data-item-id="${itemMap.carrelloItem.carrelloItemID}">X
                                    </button>
                                </c:when>
                                <c:otherwise>
                                    <%-- Utente Guest --%>
                                    <button class="remove-item-btn" data-product-id="${itemMap.prodotto.prodottoID}">X
                                    </button>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
            </table>

            <div class="cart-summary" style="width: 300px; margin-left: auto; margin-top: 20px;">
                <p>Subtotale: <span id="cart-subtotal-value"><fmt:formatNumber value="${cartData.subtotal}"
                                                                               type="currency"
                                                                               currencySymbol="€"/></span></p>
                <p>Sconti Totali: <span id="cart-discount-value" style="color: #28a745;">- <fmt:formatNumber
                        value="${cartData.totalDiscount}" type="currency" currencySymbol="€"/></span></p>
                <hr>
                <p><strong>Totale: <span id="cart-total-value"><fmt:formatNumber value="${cartData.total}"
                                                                                 type="currency"
                                                                                 currencySymbol="€"/></span></strong>
                </p>
                <a href="${pageContext.request.contextPath}/checkout" class="button" style="width: 100%;">Procedi al
                    Checkout</a>
            </div>
        </c:if>
    </div>
</div>

<script src="${pageContext.request.contextPath}/static/js/cart-ajax.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        initializeCartAjax('${pageContext.request.contextPath}');
    });
</script>

<%@ include file="footer.jspf" %>