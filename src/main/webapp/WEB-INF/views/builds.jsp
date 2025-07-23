<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<%-- Includi il CSS della libreria noUiSlider --%>
<link href="https://cdnjs.cloudflare.com/ajax/libs/noUiSlider/15.7.1/nouislider.min.css" rel="stylesheet">

<%--
    La pagina ora utilizza la stessa struttura della pagina prodotti per coerenza.
    Container principale con display: flex
--%>
<div class="products-page-container">
    <%-- Sidebar a sinistra per i filtri --%>
    <aside class="filter-sidebar">
        <h3>Filtri</h3>

        <%-- Gruppo per il filtro del prezzo --%>
        <div class="filter-group">
            <h3>Prezzo</h3>
            <div id="price-slider" style="margin: 10px;"></div>
            <div id="price-display"></div>
        </div>

        <%-- Qui in futuro potrai aggiungere altri filtri per le build --%>

    </aside>

    <%-- Contenuto principale a destra --%>
    <div class="products-main-content">
        <%-- Header con titolo e il nuovo bottone per il Builder --%>
        <div class="filter-header">
            <h1 class="page-title">Le Nostre Build</h1>

            <%-- Nuovo bottone per il PC Builder --%>
            <a href="${pageContext.request.contextPath}/build/create" class="builder-cta-btn">
                <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <path d="M14.7 6.3a1 1 0 0 0 0 1.4l1.6 1.6a1 1 0 0 0 1.4 0l3.77-3.77a6 6 0 0 1-7.94 7.94l-6.91 6.91a2.12 2.12 0 0 1-3-3l6.91-6.91a6 6 0 0 1 7.94-7.94l-3.76 3.76z"></path>
                </svg>
                <span>Vai al Builder</span>
            </a>
        </div>

        <%-- La griglia dove verranno caricate dinamicamente le build.
             Usa la stessa classe .product-grid per riciclare lo stile. --%>
        <div id="builds-grid" class="product-grid">
            <div class="loading-placeholder">
                <p>Caricamento delle build...</p>
            </div>
        </div>
    </div>
</div>

<%-- Inclusione delle librerie e degli script JS (invariato) --%>
<script src="https://cdnjs.cloudflare.com/ajax/libs/noUiSlider/15.7.1/nouislider.min.js"></script>
<script src="${pageContext.request.contextPath}/static/js/builds-filter.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        initializeBuildsFilter('${pageContext.request.contextPath}');
    });
</script>

<%@ include file="footer.jspf" %>