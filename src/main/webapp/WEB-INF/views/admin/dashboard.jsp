<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="../header.jspf" %>

<h1>Pannello di Amministrazione</h1>

<div style="display: flex; gap: 20px; margin-top: 20px;">
    <div class="product-card" style="flex: 1;">
        <h3>Utenti Registrati</h3>
        <p style="font-size: 2em; font-weight: bold;">${totalUsers}</p>
        <a href="${pageContext.request.contextPath}/admin/users" class="button">Gestisci Utenti</a>
    </div>
    <div class="product-card" style="flex: 1;">
        <h3>Prodotti in Catalogo</h3>
        <p style="font-size: 2em; font-weight: bold;">${totalProducts}</p>
        <a href="${pageContext.request.contextPath}/admin/products" class="button">Gestisci Prodotti</a>
    </div>
    <div class="product-card" style="flex: 1;">
        <h3>Ordini Totali</h3>
        <p style="font-size: 2em; font-weight: bold;">${totalOrders}</p>
        <a href="${pageContext.request.contextPath}/admin/orders" class="button">Visualizza Ordini</a>
    </div>
    <div class="product-card" style="flex: 1;">
        <h3>Crea Build pubblica</h3>
        <p style="font-size: 2em; font-weight: bold;">${totalPublicBuilds}</p>
        <a href="${pageContext.request.contextPath}/admin/publicbuild" class="button">Visualizza Build Pubbliche</a>
    </div>
</div>

<%@ include file="../footer.jspf" %>