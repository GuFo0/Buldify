<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../header.jspf" %>

<h1>Gestione Prodotti</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard"> ← Torna alla Dashboard</a>
<a href="${pageContext.request.contextPath}/admin/products/add" class="button" style="float: right;">Aggiungi Prodotto</a>

<table class="cart-table" style="margin-top: 20px;">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Marca</th>
            <th>Prezzo</th>
            <th>Quantità</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${products}" var="product">
            <tr>
                <td>${product.prodottoID}</td>
                <td>${product.nome}</td>
                <td>${product.marca}</td>
                <td><fmt:formatNumber value="${product.prezzo}" type="currency" currencySymbol="€" /></td>
                <td>${product.quantita}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="../footer.jspf" %>