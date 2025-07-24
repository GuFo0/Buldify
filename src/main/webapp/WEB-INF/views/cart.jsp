<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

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