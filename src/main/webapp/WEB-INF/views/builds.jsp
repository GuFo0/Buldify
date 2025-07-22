<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<h1>Build Pre-configurate</h1>
<p>Scopri le nostre configurazioni ottimizzate dagli esperti.</p>

<%-- TODO: Aggiungere i controlli per il filtro (menu a tendina per componenti, slider per il prezzo) --%>

<div class="product-grid">
    <c:forEach items="${builds}" var="build">
        <%-- Recuperiamo l'immagine del case e il prezzo totale dalle mappe preparate dal servlet --%>
        <c:set var="caseImg" value="${caseImages[build.buildID]}" />
        <c:set var="totalPrice" value="${buildPrices[build.buildID]}" />

        <div class="product-card">
                <c:if test="${not empty sessionScope.user}">
                <c:forEach items="${privateBuildsForUser}" var="privateBuild">
                    <c:if test="${privateBuild.buildID == build.buildID}">
                        <div style="position: absolute; top: 10px; right: -5px; background-color: #007bff; color: white; padding: 5px 10px; font-size: 0.8em; border-radius: 3px;">
                            La Mia Build
                        </div>
                    </c:if>
                </c:forEach>
            </c:if>
            <%-- L'immagine è quella del case usato nella build --%>
            <img src="${pageContext.request.contextPath}/static/${caseImg}" alt="${build.nome}">
            <h3>${build.nome}</h3>

            <%-- Il prezzo ora è dinamico e calcolato correttamente --%>
            <p class="price">
                <fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="€" />
            </p>

            <a href="${pageContext.request.contextPath}/build/details?id=${build.buildID}" class="button">Visualizza Dettagli</a>
        </div>
    </c:forEach>
</div>

<%@ include file="footer.jspf" %>