<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="java.util.Arrays" %>
<%@ include file="header.jspf" %>

<style>
    .products-page-container {
        display: flex;
        gap: 30px;
        max-width: 1400px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .filter-sidebar {
        flex: 0 0 280px;
        background: var(--bg-card);
        border-radius: 12px;
        padding: 25px;
        box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
        height: fit-content;
        position: sticky;
        top: 150px;
    }

    .products-main-content {
        flex: 1;
    }

    .page-title {
        font-size: 2.5rem;
        margin-bottom: 2rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
    }

    .filter-group {
        margin-bottom: 25px;
        padding-bottom: 15px;
        border-bottom: 1px solid var(--border-color);
    }

    .filter-group h3 {
        font-size: 1.3rem;
        color: var(--violet-300);
        margin-bottom: 15px;
        padding-bottom: 8px;
        border-bottom: 2px solid var(--violet-700);
    }

    .filter-group ul {
        list-style: none;
        padding-left: 0;
    }

    .filter-group ul ul {
        padding-left: 20px;
    }

    .filter-group label {
        display: flex;
        align-items: center;
        gap: 10px;
        padding: 8px 0;
        cursor: pointer;
        transition: all 0.2s;
        color: var(--text-secondary);
    }

    .filter-group label:hover {
        color: var(--text-primary);
    }

    .filter-group input[type="checkbox"] {
        width: 18px;
        height: 18px;
        accent-color: var(--violet-500);
        cursor: pointer;
    }

    .filter-btn {
        width: 100%;
        padding: 14px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1rem;
        cursor: pointer;
        transition: all 0.3s;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .filter-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .no-products {
        grid-column: 1 / -1;
        text-align: center;
        padding: 3rem;
        background: var(--bg-card);
        border-radius: 12px;
        border: 1px dashed var(--violet-500);
        color: var(--text-secondary);
    }

    .filter-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        margin-bottom: 2rem;
    }

    .filter-results {
        color: var(--text-secondary);
        font-size: 1.1rem;
    }

    .clear-filters {
        background: transparent;
        border: 1px solid var(--violet-500);
        color: var(--violet-300);
        padding: 8px 16px;
        border-radius: 8px;
        cursor: pointer;
        transition: all 0.3s;
    }

    .clear-filters:hover {
        background: rgba(138, 43, 226, 0.15);
    }

    @media (max-width: 768px) {
        .products-page-container {
            flex-direction: column;
        }

        .filter-sidebar {
            position: relative;
            top: 0;
        }
    }
</style>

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