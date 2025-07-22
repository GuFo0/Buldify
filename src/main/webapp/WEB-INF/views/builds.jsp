<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<h1>Build Pre-configurate</h1>
<p>Scopri le nostre configurazioni ottimizzate dagli esperti.</p>

<%-- TODO: Add filter controls here (dropdowns for components, price slider) --%>

<div class="product-grid">
    <c:forEach items="${builds}" var="entry">
        <c:set var="build" value="${entry.key}" />
        <c:set var="costruzione" value="${entry.value}" />
        <c:set var="caseImage" value="${caseImages[build.buildID].immaginePath}" />

        <div class="product-card">
            <%-- The image is from the case used in the build --%>
            <img src="${pageContext.request.contextPath}/static/${caseImage}" alt="${build.nome}">
            <h3>${build.nome}</h3>
            <%-- TODO: Calculate and display total price --%>
            <p class="price">€1,234.56</p>
            <a href="${pageContext.request.contextPath}/build/details?id=${build.buildID}" class="button">Visualizza Dettagli</a>
        </div>
    </c:forEach>
</div>

<%@ include file="footer.jspf" %>