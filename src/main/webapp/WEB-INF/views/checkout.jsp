<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<h1>Checkout</h1>

<div class="checkout-container" style="display: flex; gap: 40px;">
    <div class="shipping-form" style="flex: 1;">
        <h3>Indirizzo di Spedizione</h3>
        <form action="checkout" method="post">
            <label for="indirizzo">Indirizzo:</label>
            <input type="text" id="indirizzo" name="indirizzo" value="${sessionScope.user.indirizzo}" required>

            <label for="cap">CAP:</label>
            <input type="text" id="cap" name="cap" value="${sessionScope.user.cap}" required pattern="[0-9]{5}">

            <p>Metodo di Pagamento: Carta di Credito (simulato)</p>

            <button type="submit" class="button">Completa Ordine</button>
        </form>
    </div>

    <div class="order-summary" style="flex: 1;">
        <h3>Riepilogo Ordine</h3>
        <p>Subtotale: <fmt:formatNumber value="${cartData.subtotal}" type="currency" currencySymbol="€" /></p>
        <p>Sconti: <span style="color: #28a745;">- <fmt:formatNumber value="${cartData.totalDiscount}" type="currency" currencySymbol="€" /></span></p>
        <hr>
        <p><strong>Totale: <fmt:formatNumber value="${cartData.total}" type="currency" currencySymbol="€" /></strong></p>
    </div>
</div>

<%@ include file="footer.jspf" %>