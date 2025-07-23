<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="java.util.Arrays" %>
<%@ include file="header.jspf" %>



<div class="products-page-container">
    <aside class="filter-sidebar">
        <h3>Filtri</h3>
        <form action="products" method="get">
            <div class="filter-group">
                <h3>Categorie</h3>
                <ul>
                    <li>
                        <label>
                            <input type="checkbox" name="cat_prodotto" value="Hardware"
                                   <c:if test="${prodottoSet.contains('Hardware')}">checked</c:if>>
                            <span>Hardware</span>
                        </label>
                        <ul>
                            <li><label><input type="checkbox" name="cat_hardware" value="CPU" <c:if test="${hardwareSet.contains('CPU')}">checked</c:if>> CPU</label></li>
                            <li><label><input type="checkbox" name="cat_hardware" value="GPU" <c:if test="${hardwareSet.contains('GPU')}">checked</c:if>> GPU</label></li>
                            <li><label><input type="checkbox" name="cat_hardware" value="RAM" <c:if test="${hardwareSet.contains('RAM')}">checked</c:if>> RAM</label></li>
                            <li><label><input type="checkbox" name="cat_hardware" value="PSU" <c:if test="${hardwareSet.contains('PSU')}">checked</c:if>> PSU</label></li>
                            <li><label><input type="checkbox" name="cat_hardware" value="SchedaMadre" <c:if test="${hardwareSet.contains('SchedaMadre')}">checked</c:if>> Scheda Madre</label></li>
                            <li><label><input type="checkbox" name="cat_hardware" value="CasePC" <c:if test="${hardwareSet.contains('CasePC')}">checked</c:if>> Case PC</label></li>
                            <li>
                                <label>
                                    <input type="checkbox" name="cat_hardware" value="Archiviazione" <c:if test="${hardwareSet.contains('Archiviazione')}">checked</c:if>>
                                    <span>Archiviazione</span>
                                </label>
                                <ul>
                                    <li><label><input type="checkbox" name="cat_archiviazione" value="SSD" <c:if test="${archiviazioneSet.contains('SSD')}">checked</c:if>> SSD</label></li>
                                    <li><label><input type="checkbox" name="cat_archiviazione" value="HDD" <c:if test="${archiviazioneSet.contains('HDD')}">checked</c:if>> HDD</label></li>
                                </ul>
                            </li>
                        </ul>
                    </li>
                    <li>
                        <label>
                            <input type="checkbox" name="cat_prodotto" value="Periferica"
                                   <c:if test="${prodottoSet.contains('Periferica')}">checked</c:if>>
                            <span>Periferica</span>
                        </label>
                        <ul>
                            <li><label><input type="checkbox" name="cat_periferica" value="Mouse" <c:if test="${perifericaSet.contains('Mouse')}">checked</c:if>> Mouse</label></li>
                            <li><label><input type="checkbox" name="cat_periferica" value="Tastiera" <c:if test="${perifericaSet.contains('Tastiera')}">checked</c:if>> Tastiera</label></li>
                            <li><label><input type="checkbox" name="cat_periferica" value="Monitor" <c:if test="${perifericaSet.contains('Monitor')}">checked</c:if>> Monitor</label></li>
                            <li><label><input type="checkbox" name="cat_periferica" value="Cuffie" <c:if test="${perifericaSet.contains('Cuffie')}">checked</c:if>> Cuffie</label></li>
                        </ul>
                    </li>
                </ul>
            </div>
            <button type="submit" class="filter-btn">Applica Filtri</button>
        </form>
    </aside>

    <div class="products-main-content">
        <div class="filter-header">
            <h1 class="page-title">Tutti i Prodotti</h1>
            <div class="filter-results">
                <c:choose>
                    <c:when test="${not empty products}">
                        <span>${products.size()} prodotti trovati</span>
                    </c:when>
                    <c:otherwise>
                        <span>Nessun prodotto trovato</span>
                    </c:otherwise>
                </c:choose>
                <c:if test="${not empty param.cat_prodotto || not empty param.cat_hardware || not empty param.cat_periferica || not empty param.cat_archiviazione}">
                    <button class="clear-filters" onclick="location.href='products'">Cancella filtri</button>
                </c:if>
            </div>
        </div>

        <c:if test="${empty products}">
            <div class="no-products">
                <svg xmlns="http://www.w3.org/2000/svg" width="48" height="48" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" style="margin-bottom: 1rem;">
                    <circle cx="12" cy="12" r="10"></circle>
                    <line x1="12" y1="8" x2="12" y2="12"></line>
                    <line x1="12" y1="16" x2="12.01" y2="16"></line>
                </svg>
                <h3>Nessun prodotto trovato</h3>
                <p>Prova a modificare i filtri di ricerca o <a href="products" style="color: var(--violet-300);">cancella tutti i filtri</a></p>
            </div>
        </c:if>

        <div class="product-grid">
            <c:forEach items="${products}" var="product">
                <div class="product-card">
                    <a href="${pageContext.request.contextPath}/product-details?id=${product.prodottoID}">
                        <div class="product-image">
                            <img src="${pageContext.request.contextPath}/static/${product.immaginePath}"
                                 alt="${product.nome}"
                                 loading="lazy">
                        </div>
                        <div class="product-info">
                            <h3 class="product-title">${product.nome}</h3>
                            <div class="product-price">
                                <span class="price"><fmt:formatNumber value="${product.prezzo}" type="currency" currencySymbol="€" /></span>
                                <span class="btn" style="padding: 8px 16px; font-size: 0.9rem;">Dettagli</span>
                            </div>
                        </div>
                    </a>
                </div>
            </c:forEach>
        </div>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Function to handle parent-child checkbox logic
        function setupParentCheckbox(parentSelector, childSelector) {
            const parent = document.querySelector(parentSelector);
            const children = document.querySelectorAll(childSelector);

            if (!parent) return;

            // When the parent is clicked, update all children
            parent.addEventListener('change', function() {
                children.forEach(child => {
                    child.checked = parent.checked;
                });
            });

            // When a child is clicked, check if all siblings are checked
            children.forEach(child => {
                child.addEventListener('change', function() {
                    // If any child is unchecked, uncheck the parent
                    if (!this.checked) {
                        parent.checked = false;
                    } else {
                        // Check if all children are now checked
                        const allChecked = Array.from(children).every(c => c.checked);
                        if (allChecked) {
                            parent.checked = true;
                        }
                    }
                });
            });
        }

        // Setup the relationships
        setupParentCheckbox('input[name="cat_prodotto"][value="Hardware"]', 'ul input[name="cat_hardware"]');
        setupParentCheckbox('input[name="cat_prodotto"][value="Periferica"]', 'ul input[name="cat_periferica"]');
        setupParentCheckbox('input[name="cat_hardware"][value="Archiviazione"]', 'ul input[name="cat_archiviazione"]');

    });
</script>

<%@ include file="footer.jspf" %>