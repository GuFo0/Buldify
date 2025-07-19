<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="java.util.Arrays" %>
<%@ include file="header.jspf" %>

<style>
    /* Add some styles for the new layout */
    .products-page-container {
        display: flex;
        gap: 20px;
    }
    .filter-sidebar {
        flex: 0 0 220px; /* Sidebar width */
        padding: 15px;
        border-radius: 8px;
        height: fit-content;
    }
    .products-main-content {
        flex: 1;
    }
    .filter-group {
        margin-bottom: 20px;
    }
    .filter-group h3 {
        margin-top: 0;
        padding-bottom: 5px;
    }
    .filter-group ul {
        list-style: none;
        padding-left: 0;
    }
    .filter-group ul ul {
        padding-left: 20px; /* Indent sub-categories */
    }
</style>

<h1>Tutti i Prodotti</h1>

<div class="products-page-container">
    <%-- In products.jsp --%>
<aside class="filter-sidebar">
    <form action="products" method="get">
        <div class="filter-group">
            <h3>Categorie</h3>
            <ul>
                <li>
                    <label>
                        <%-- The check is now simple and clean --%>
                        <input type="checkbox" name="cat_prodotto" value="Hardware"
                               <c:if test="${prodottoSet.contains('Hardware')}">checked</c:if>>
                        Hardware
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
                                Archiviazione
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
                        Periferica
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
        <button type="submit" style="width: 100%;">Filtra</button>
    </form>
</aside>

    <%-- Main Content Area for Products --%>
    <div class="products-main-content">
        <c:if test="${empty products}">
            <p>Nessun prodotto trovato con i filtri selezionati.</p>
        </c:if>
        <div class="product-grid">
            <c:forEach items="${products}" var="product">
                <div class="product-card">
                    <a href="product-details?id=${product.prodottoID}">
                        <img src="${pageContext.request.contextPath}/static/${product.immaginePath}" alt="${product.nome}">
                        <h3>${product.nome}</h3>
                    </a>
                    <p class="price"><fmt:formatNumber value="${product.prezzo}" type="currency" currencySymbol="€" /></p>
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