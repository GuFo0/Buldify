<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<div class="checkout-container">
    <div class="checkout-header">
        <h1 class="checkout-title">Checkout</h1>
        <p class="checkout-description">Completa il tuo ordine inserendo i dati di spedizione</p>
    </div>

    <div class="checkout-content">
        <div class="shipping-form">
            <h2 class="section-title">Dettagli di Spedizione</h2>

            <form action="${pageContext.request.contextPath}/checkout" method="post">
                <div class="form-row">
                    <div class="form-group">
                        <label for="indirizzo">Indirizzo</label>
                        <input type="text" id="indirizzo" name="indirizzo" value="${sessionScope.user.indirizzo}" required>
                    </div>

                    <div class="form-group">
                        <label for="cap">Codice Postale (CAP)</label>
                        <input type="text" id="cap" name="cap" value="${sessionScope.user.cap}" required pattern="[0-9]{5}">
                    </div>
                </div>
                <div class="payment-method">
                    <p>Metodo di Pagamento: Carta di Credito (simulato)</p>
                </div>

                <button type="submit" class="complete-order-btn">Completa Ordine</button>
            </form>
        </div>

        <div class="order-summary">
            <h2 class="section-title">Riepilogo Ordine</h2>

            <div class="summary-item">
                <span class="summary-label">Subtotale</span>
                <span class="summary-value">
                    <fmt:formatNumber value="${cartData.subtotal}" type="currency" currencySymbol="€" />
                </span>
            </div>

            <div class="summary-item">
                <span class="summary-label">Sconti</span>
                <span class="summary-value discount-value">
                    - <fmt:formatNumber value="${cartData.totalDiscount}" type="currency" currencySymbol="€" />
                </span>
            </div>

            <div class="total-row">
                <span class="total-label">Totale</span>
                <span class="total-value">
                    <fmt:formatNumber value="${cartData.total}" type="currency" currencySymbol="€" />
                </span>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>