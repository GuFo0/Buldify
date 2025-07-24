<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>


<c:set var="caseProduct" value="${components['CasePC']}" />

<div class="build-details-container">
    <div class="build-image">
        <img src="${pageContext.request.contextPath}/static/${caseProduct.immaginePath}" alt="Immagine del case">
    </div>

    <div class="build-info">
        <h1 class="build-title">${build.nome}</h1>

        <%-- Calculate total price --%>
        <c:set var="totalPrice" value="0" />
        <c:forEach items="${components.values()}" var="component">
            <c:set var="totalPrice" value="${totalPrice + component.prezzo}" />
        </c:forEach>
        <p class="build-price"><fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="€" /></p>

        <div class="components-section">
            <h2 class="section-title">Componenti</h2>
            <ul class="component-list">
                <c:forEach items="${components}" var="entry">
                    <li class="component-item">
                        <span class="component-name">${entry.key}:</span>
                        <span class="component-value">
                            <a href="${pageContext.request.contextPath}/product-details?id=${entry.value.prodottoID}">
                                    ${entry.value.nome}
                            </a>
                        </span>
                    </li>
                </c:forEach>
            </ul>
        </div>

        <div class="action-buttons">
            <%-- The "Copy" button is available to any logged-in user --%>
            <c:if test="${not empty sessionScope.user}">
                <form action="${pageContext.request.contextPath}/build/copy" method="post">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="action-btn copy-btn">
                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                            <rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect>
                            <path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path>
                        </svg>
                        Copia Build
                    </button>
                </form>
            </c:if>

            <%-- "Edit" and "Delete" buttons are only shown if this is a private build AND the current user is the owner --%>
            <c:if test="${not empty buildPrivata && sessionScope.user.clienteID == buildPrivata.clienteID}">
                <a href="href="${pageContext.request.contextPath}/build/edit?id=${build.buildID}" class="action-btn edit-btn">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
                        <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
                    </svg>
                    Modifica
                </a>

                <form action="${pageContext.request.contextPath}/build/delete" method="post"
                      onsubmit="return confirm('Sei sicuro di voler eliminare questa build?');">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="action-btn delete-btn">
                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                            <polyline points="3 6 5 6 21 6"></polyline>
                            <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
                        </svg>
                        Elimina
                    </button>
                </form>
            </c:if>

            <form action="${pageContext.request.contextPath}/build-to-cart" method="post">
                <input type="hidden" name="buildId" value="${build.buildID}">
                <button type="submit" class="action-btn add-to-cart-btn">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <circle cx="9" cy="21" r="1"></circle>
                        <circle cx="20" cy="21" r="1"></circle>
                        <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
                    </svg>
                    Aggiungi al Carrello
                </button>
            </form>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>