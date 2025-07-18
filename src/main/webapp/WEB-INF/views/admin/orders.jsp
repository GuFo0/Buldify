<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../header.jspf" %>

<h1>Visualizzazione Ordini</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard"> ← Torna alla Dashboard</a>

<table class="cart-table" style="margin-top: 20px;">
    <thead>
        <tr>
            <th>ID Ordine</th>
            <th>ID Cliente</th>
            <th>Data</th>
            <th>Stato</th>
            <th>Totale</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${orders}" var="order">
            <tr>
                <td>#${order.ordineID}</td>
                <td>${order.clienteID}</td>
                <td><fmt:formatDate value="${order.dataOrdine}" type="both" dateStyle="medium" timeStyle="short" /></td>
                <td>${order.stato}</td>
                <td><fmt:formatNumber value="${order.totale}" type="currency" currencySymbol="€" /></td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="../footer.jspf" %>