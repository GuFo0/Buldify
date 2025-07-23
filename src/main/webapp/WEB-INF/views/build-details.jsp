<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<style>
    .build-details-container { display: flex; gap: 30px; }
    .build-image { flex: 1; }
    .build-info { flex: 2; }
    .component-list { list-style: none; padding: 0; }
    .component-list li { display: flex; justify-content: space-between; padding: 10px; border-bottom: 1px solid #eee; }
    .component-list li:last-child { border-bottom: none; }
    .component-list .component-name { font-weight: bold; }
    .action-buttons { margin-top: 20px; display: flex; gap: 10px; }
</style>

<%-- Retrieve the case product from the components map to get its image --%>
<c:set var="caseProduct" value="${components['CasePC']}" />

<div class="build-details-container">
    <div class="build-image">
        <img src="${pageContext.request.contextPath}/static/${caseProduct.immaginePath}" alt="Immagine del case"
             style="max-width: 100%; border-radius: 8px;">
    </div>

    <div class="build-info">
        <h1>${build.nome}</h1>

        <%-- Calculate total price --%>
        <c:set var="totalPrice" value="0" />
        <c:forEach items="${components.values()}" var="component">
            <c:set var="totalPrice" value="${totalPrice + component.prezzo}" />
        </c:forEach>
        <p class="price"><fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="€" /></p>

        <h3>Componenti</h3>
        <ul class="component-list">
            <c:forEach items="${components}" var="entry">
                <li>
                    <span class="component-name">${entry.key}:</span>
                    <span>
                        <a href="${pageContext.request.contextPath}/product-details?id=${entry.value.prodottoID}">
                                ${entry.value.nome}
                        </a>
                    </span>
                </li>
            </c:forEach>
        </ul>

        <div class="action-buttons">
            <%-- The "Copy" button is available to any logged-in user --%>
            <c:if test="${not empty sessionScope.user}">
                <form action="${pageContext.request.contextPath}/build/copy" method="post">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="button">Copia Build</button>
                </form>
            </c:if>

            <%-- "Edit" and "Delete" buttons are only shown if this is a private build AND the current user is the owner --%>
            <c:if test="${not empty buildPrivata && sessionScope.user.clienteID == buildPrivata.clienteID}">
                <a href="#" class="button" style="background-color: #ffc107; color: #212529;">Modifica</a>

                <form action="${pageContext.request.contextPath}/build/delete" method="post"
                      onsubmit="return confirm('Sei sicuro di voler eliminare questa build?');">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="button" style="background-color: #dc3545;">Elimina</button>
                </form>
            </c:if>
            <form action="${pageContext.request.contextPath}/build-to-cart" method="post">
                <input type="hidden" name="buildId" value="${build.buildID}">
                <button type="submit" class="button" style="background-color: #28a745;">Aggiungi Build al Carrello</button>
            </form>
        </div>
    </div>
</div>

