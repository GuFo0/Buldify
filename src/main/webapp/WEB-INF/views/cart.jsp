<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<h1>Il Tuo Carrello</h1>

<%-- Check if the detailedCart map passed from the servlet is empty --%>
<c:if test="${empty detailedCart}">
    <p>Il tuo carrello è vuoto.</p>
</c:if>

<%-- If the cart is not empty, display the table of items --%>
<c:if test="${not empty detailedCart}">
    <table class="cart-table">
        <thead>
            <tr>
                <th colspan="2">Prodotto</th>
                <th>Prezzo Unitario</th>
                <th>Quantità</th>
                <th>Subtotale</th>
                <th></th> <%-- Empty header for the remove button --%>
            </tr>
        </thead>
        <tbody>
            <%-- Loop through each entry in the detailedCart Map --%>
            <%-- 'entry.key' is the Carrello bean --%>
            <%-- 'entry.value' is the Prodotto bean --%>
            <c:forEach items="${detailedCart}" var="entry">
                <tr>
                    <td>
                        <%-- Use a placeholder or the real image path from the Prodotto bean --%>
                        <img src="${pageContext.request.contextPath}/static/images/${entry.value.immaginePath}" alt="${entry.value.nome}">
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/product-details?id=${entry.value.prodottoID}">
                            ${entry.value.nome}
                        </a>
                    </td>
                    <td>
                        <fmt:formatNumber value="${entry.value.prezzo}" type="currency" currencySymbol="€" />
                    </td>
                    <td>
                        <%-- Form to update the quantity of an item --%>
                        <form action="cart" method="post" style="display: flex; align-items: center; gap: 10px; margin-top: 0;">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="productId" value="${entry.value.prodottoID}">
                            <input type="number" name="quantity" value="${entry.key.quantita}" min="1" style="width: 60px; margin-bottom: 0;">
                            <button type="submit">Aggiorna</button>
                        </form>
                    </td>
                    <td>
                        <%-- Calculate and display the subtotal for this line item --%>
                        <fmt:formatNumber value="${entry.value.prezzo * entry.key.quantita}" type="currency" currencySymbol="€" />
                    </td>
                    <td>
                        <%-- Form to remove an item from the cart --%>
                        <form action="cart" method="post" style="margin-top: 0;">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="productId" value="${entry.value.prodottoID}">
                            <button type="submit" style="background-color: #dc3545;">X</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <%-- Display the grand total, passed from the servlet --%>
    <div class="cart-total">
        <strong>Totale: <fmt:formatNumber value="${cartTotal}" type="currency" currencySymbol="€" /></strong>
    </div>

    <div style="text-align: right; margin-top: 20px;">
        <a href="#" class="button">Procedi al Checkout</a>
    </div>
</c:if>

<%@ include file="footer.jspf" %>