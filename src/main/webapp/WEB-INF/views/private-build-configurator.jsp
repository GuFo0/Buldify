<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<style>
    .configurator-row { display: flex; align-items: center; margin-bottom: 15px; border-bottom: 1px solid #eee; padding-bottom: 15px; }
    .configurator-row label { font-weight: bold; width: 150px; }
    .configurator-row select { flex: 1; padding: 8px; }
    .configurator-row .price-display { width: 100px; text-align: right; font-weight: bold; }
    .total-price { text-align: right; font-size: 1.8em; margin-top: 20px; }
</style>

<h1>Crea la Tua Build</h1>

<form action="${pageContext.request.contextPath}/build/create" method="post">
    <label for="buildName">Nome della tua Build:</label>
    <input type="text" id="buildName" name="buildName" required placeholder="Es. La mia postazione da gaming">

      <%-- CPU --%>
    <div class="configurator-row">
        <label for="cpu">CPU:</label>
        <select id="cpu" name="cpu" class="component-select" required>
            <option value="">-- Seleziona una CPU --</option>
            <c:forEach items="${cpus}" var="item">
                <%-- Aggiungiamo l'attributo data-socket per la compatibilità --%>
                <option value="${item.prodottoID}" data-price="${item.prezzo}" data-socket="${item.socket}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-cpu">€0.00</span>
    </div>

    <%-- GPU --%>
    <div class="configurator-row">
        <label for="gpu">GPU:</label>
        <select id="gpu" name="gpu" class="component-select" required>
            <option value="">-- Seleziona una GPU --</option>
            <c:forEach items="${gpus}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-gpu">€0.00</span>
    </div>

    <%-- RAM --%>
    <div class="configurator-row">
        <label for="ram">RAM:</label>
        <select id="ram" name="ram" class="component-select" required>
            <option value="">-- Seleziona la RAM --</option>
            <c:forEach items="${rams}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-ram">€0.00</span>
    </div>

    <%-- PSU --%>
    <div class="configurator-row">
        <label for="psu">PSU:</label>
        <select id="psu" name="psu" class="component-select" required>
            <option value="">-- Seleziona la PSU --</option>
            <c:forEach items="${psus}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-psu">€0.00</span>
    </div>

    <%-- Motherboard (inizialmente disabilitata) --%>
    <div class="configurator-row">
        <label for="mobo">Scheda Madre:</label>
        <select id="mobo" name="mobo" class="component-select" required disabled>
            <option value="">-- Prima seleziona una CPU --</option>
            <%-- Le opzioni verranno popolate da AJAX --%>
        </select>
        <span class="price-display" id="price-mobo">€0.00</span>
    </div>

    <%-- Case (inizialmente disabilitato) --%>
    <div class="configurator-row">
        <label for="casepc">Case:</label>
        <select id="casepc" name="casepc" class="component-select" required disabled>
            <option value="">-- Prima seleziona una Scheda Madre --</option>
            <%-- Le opzioni verranno popolate da AJAX --%>
        </select>
        <span class="price-display" id="price-casepc">€0.00</span>
    </div>


    <%-- Storage --%>
    <div class="configurator-row">
        <label for="storage">Archiviazione:</label>
        <select id="storage" name="storage" class="component-select" required>
            <option value="">-- Seleziona un'archiviazione --</option>
            <c:forEach items="${storage}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-storage">€0.00</span>
    </div>

    <%-- Headset --%>
    <div class="configurator-row">
        <label for="headset">Cuffie:</label>
        <select id="headset" name="headset" class="component-select">
            <option value="">-- Seleziona un paio di cuffie --</option>
            <c:forEach items="${headsets}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-headset">€0.00</span>
    </div>

    <%-- Monitor --%>
    <div class="configurator-row">
        <label for="monitor">Monitor:</label>
        <select id="monitor" name="monitor" class="component-select">
            <option value="">-- Seleziona un monitor --</option>
            <c:forEach items="${monitors}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-monitor">€0.00</span>
    </div>

    <%-- Mouse --%>
    <div class="configurator-row">
        <label for="mouse">Mouse:</label>
        <select id="mouse" name="mouse" class="component-select">
            <option value="">-- Seleziona un mouse --</option>
            <c:forEach items="${mouses}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-mouse">€0.00</span>
    </div>

    <%-- Keyboard --%>
    <div class="configurator-row">
        <label for="keyboard">Tastiera:</label>
        <select id="keyboard" name="keyboard" class="component-select">
            <option value="">-- Seleziona una tastiera --</option>
            <c:forEach items="${keyboards}" var="item">
                <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
            </c:forEach>
        </select>
        <span class="price-display" id="price-keyboard">€0.00</span>
    </div>


    <div class="total-price">
        <strong>Totale: <span id="total-price-value">€0.00</span></strong>
    </div>

    <button type="submit" class="button" style="margin-top: 20px;">Salva la mia Build</button>
</form>

<script src="${pageContext.request.contextPath}/static/js/build-configurator.js"></script>

<%-- 2. Avvia lo script quando la pagina è pronta, passando il contextPath --%>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Chiama la funzione definita nel file esterno e le passa il contextPath
        initializeConfigurator('${pageContext.request.contextPath}');
    });
</script>

<%@ include file="footer.jspf" %>