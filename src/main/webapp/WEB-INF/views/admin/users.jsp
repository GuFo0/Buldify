<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../header.jspf" %>

<h1>Gestione Utenti</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard"> ← Torna alla Dashboard</a>

<table class="cart-table" style="margin-top: 20px;">
    <thead>
        <tr>
            <th>ID</th>
            <th>Nome</th>
            <th>Cognome</th>
            <th>Email</th>
            <th>Telefono</th>
        </tr>
    </thead>
    <tbody>
        <c:forEach items="${users}" var="user">
            <tr>
                <td>${user.clienteID}</td>
                <td>${user.nome}</td>
                <td>${user.cognome}</td>
                <td>${user.email}</td>
                <td>${user.telefono}</td>
            </tr>
        </c:forEach>
    </tbody>
</table>

<%@ include file="../footer.jspf" %>