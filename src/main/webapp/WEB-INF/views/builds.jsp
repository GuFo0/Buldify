<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<%-- Aggiungi il CSS di noUiSlider (puoi metterlo in header.jspf se lo usi altrove) --%>
<link href="https://cdnjs.cloudflare.com/ajax/libs/noUiSlider/15.7.1/nouislider.min.css" rel="stylesheet">

<h1>Le Nostre Build</h1>
<p>Scopri le configurazioni ottimizzate o visualizza le tue build personalizzate.</p>

<%-- Contenitore per i filtri --%>
<div class="filter-sidebar" style="margin-bottom: 20px; padding: 20px; background: #fff; border-radius: 8px; max-width: 500px;">
    <h4>Filtra per Prezzo</h4>
    <%-- Elemento HTML che verrà trasformato in uno slider --%>
    <div id="price-slider"></div>
    <%-- Elemento per mostrare l'intervallo di prezzo selezionato --%>
    <div id="price-display" style="margin-top: 10px; font-weight: bold; text-align: center;"></div>
</div>

<%-- La griglia dove verranno caricate dinamicamente le build --%>
<div id="builds-grid" class="product-grid">
    <p>Caricamento delle build...</p>
</div>

<%-- Includi la libreria JS dello slider --%>
<script src="https://cdnjs.cloudflare.com/ajax/libs/noUiSlider/15.7.1/nouislider.min.js"></script>
<%-- Includi il nostro script personalizzato --%>
<script src="${pageContext.request.contextPath}/static/js/builds-filter.js"></script>
<script>
    // Avvia lo script quando la pagina è pronta, passando il context path
    document.addEventListener('DOMContentLoaded', function() {
        initializeBuildsFilter('${pageContext.request.contextPath}');
    });
</script>

<%@ include file="footer.jspf" %>