<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../header.jspf" %>

<h1>Build Pre-configurate</h1>
<p>Scopri le nostre configurazioni ottimizzate dagli esperti.</p>
<a href="${pageContext.request.contextPath}/admin/publicbuild/create" class="button" style="float: right;">Crea nuove build</a>

<%-- TODO: Add filter controls here (dropdowns for components, price slider) --%>

<div class="product-grid">
    <c:forEach items="${publicBuilds}" var="entry">
        <c:set var="publicBuild" value="${entry.key}" />
        <c:set var="costruzione" value="${entry.value}" />
        <c:set var="name" value="${names[publicBuild.buildPubblicaID]}" />
        <c:set var="caseImage" value="${caseImages[publicBuild.buildPubblicaID].immaginePath}" />

        <div class="product-card">
            <%-- The image is from the case used in the build --%>
            <img src="${pageContext.request.contextPath}/static/${caseImage}" alt="${name}">
            <h3>${name}</h3>
            <%-- TODO: Calculate and display total price --%>
            <p class="price">€1,234.56</p>
            <a href="#" class="button">Visualizza Dettagli</a>
        </div>
    </c:forEach>
</div>

<%@ include file="../footer.jspf" %>