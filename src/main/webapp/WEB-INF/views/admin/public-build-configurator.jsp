<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="../header.jspf" %>

<style>
    /* Stili Generali e Layout Principale */
    .builds-container {
        max-width: 1400px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .builds-header {
        text-align: center;
        margin-bottom: 2rem;
    }

    .builds-title {
        font-size: 2.5rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 1rem;
    }

    .builds-description {
        color: var(--text-secondary);
        font-size: 1.2rem;
        max-width: 800px;
        margin: 0 auto 2rem;
    }

    /* Stili per Pulsanti */
    .action-btn {
        padding: 14px 25px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
        display: block;
        width: fit-content;
        margin: 0 auto 2rem auto;
    }

    .action-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    /* Stili per il Form di Configurazione */
    .configurator-form-container {
        background: var(--bg-card);
        border-radius: 12px;
        padding: 30px;
        border: 1px solid var(--border-color);
        margin-bottom: 2rem;
    }

    .configurator-form-container h1 {
        text-align: center;
        margin-bottom: 2rem;
        font-size: 2rem;
    }

    .configurator-row {
        display: flex;
        flex-wrap: wrap;
        align-items: center;
        margin-bottom: 20px;
        border-bottom: 1px solid var(--border-color);
        padding-bottom: 20px;
        gap: 15px;
    }

    .configurator-row label {
        font-weight: 600;
        width: 150px;
        color: var(--text-secondary);
    }

    .configurator-row select, .configurator-row input {
        flex: 1;
        min-width: 200px;
        padding: 12px 15px;
        border-radius: 10px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1rem;
    }

    .configurator-row .price-display {
        width: 120px;
        text-align: right;
        font-weight: bold;
        font-size: 1.1rem;
    }

    .total-price {
        text-align: right;
        font-size: 2em;
        font-weight: 800;
        margin-top: 25px;
        color: var(--violet-300);
    }

    /* Filtri */
    .filters-container {
        background: var(--bg-card);
        border-radius: 12px;
        padding: 25px;
        border: 1px solid var(--border-color);
        margin-bottom: 2rem;
        display: flex;
        flex-wrap: wrap;
        gap: 20px;
    }

    .filter-group { flex: 1; min-width: 200px; }
    .filter-group label { display: block; margin-bottom: 8px; font-weight: 500; color: var(--text-secondary); }
    .filter-group select, .filter-group input { width: 100%; padding: 12px 15px; border-radius: 10px; border: 1px solid var(--border-color); background: var(--bg-secondary); color: var(--text-primary); font-size: 1rem; }
    .filter-btn { align-self: flex-end; }


    /* Griglia Prodotti */
    .product-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 28px; margin: 2rem 0; }
    .product-card { background: var(--bg-card); border: 1px solid var(--border-color); border-radius: 12px; overflow: hidden; transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.1); position: relative; }
    .product-card:hover { transform: translateY(-8px); box-shadow: 0 12px 30px rgba(138, 43, 226, 0.2); border-color: var(--violet-500); }
    .my-build-badge { position: absolute; top: 15px; right: -5px; background: var(--violet-600); color: white; padding: 5px 15px; font-size: 0.9rem; font-weight: 600; border-radius: 20px 0 0 20px; box-shadow: 0 4px 8px rgba(0,0,0,0.2); z-index: 2; }
    .product-image { height: 200px; display: flex; align-items: center; justify-content: center; background: linear-gradient(45deg, var(--gray-800), var(--gray-850)); padding: 20px; overflow: hidden; }
    .product-image img { max-height: 100%; max-width: 100%; object-fit: contain; transition: transform 0.4s ease; }
    .product-card:hover .product-image img { transform: scale(1.08); }
    .product-info { padding: 22px; }
    .product-title { font-size: 1.1rem; margin-bottom: 12px; color: var(--text-primary); min-height: 3.2em; }
    .product-price { font-size: 1.3rem; font-weight: 700; color: var(--violet-300); margin: 1rem 0; }
    .view-details-btn { display: block; width: 100%; padding: 12px; text-align: center; text-decoration: none; margin-top: 10px; }

    @media (max-width: 768px) {
        .filters-container, .configurator-row { flex-direction: column; }
        .filter-btn, .action-btn { width: 100%; }
        .configurator-row label { width: 100%; text-align: left; }
        .configurator-row .price-display { width: 100%; text-align: left; margin-top: 10px; }
    }
</style>

<div class="builds-container">

    <!-- Intestazione Pagina -->
    <div class="builds-header">
        <h1 class="builds-title">Le Nostre Build</h1>
        <p class="builds-description">Scopri le configurazioni ottimizzate o creane una tua da zero.</p>
    </div>

    <!-- Pulsante per mostrare il form di creazione -->
    <button id="toggle-form-btn" class="action-btn">Crea la Tua Build</button>

    <!-- Form di Configurazione (Nascosto di Default) -->
    <div id="configurator-form-container" class="configurator-form-container" style="display: none;">
        <h1>Crea la Tua Build Personalizzata</h1>
        <form action="${pageContext.request.contextPath}/admin/publicbuild/create" method="post">

            <div class="configurator-row">
                <label for="buildName">Nome della tua Build:</label>
                <input type="text" id="buildName" name="buildName" required placeholder="Es. La mia postazione da gaming" style="flex-grow: 2;">
            </div>

            <!-- Componenti -->
            <%-- CPU --%>
            <div class="configurator-row">
                <label for="cpu">CPU:</label>
                <select id="cpu" name="cpu" class="component-select" required>
                    <option value="">-- Seleziona una CPU --</option>
                    <c:forEach items="${cpus}" var="item">
                        <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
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

            <%-- Motherboard --%>
            <div class="configurator-row">
                <label for="mobo">Scheda Madre:</label>
                <select id="mobo" name="mobo" class="component-select" required>
                    <option value="">-- Seleziona una Scheda Madre --</option>
                    <c:forEach items="${mobos}" var="item">
                        <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
                    </c:forEach>
                </select>
                <span class="price-display" id="price-mobo">€0.00</span>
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

            <%-- Case --%>
            <div class="configurator-row">
                <label for="case">Case:</label>
                <select id="case" name="case" class="component-select" required>
                    <option value="">-- Seleziona un Case --</option>
                    <c:forEach items="${cases}" var="item">
                        <option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option>
                    </c:forEach>
                </select>
                <span class="price-display" id="price-case">€0.00</span>
            </div>

            <%-- Periferiche (Opzionali) --%>
            <div class="configurator-row">
                <label for="headset">Cuffie:</label>
                <select id="headset" name="headset" class="component-select">
                    <option value="">-- Nessuna --</option>
                    <c:forEach items="${headsets}" var="item"><option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option></c:forEach>
                </select>
                <span class="price-display" id="price-headset">€0.00</span>
            </div>
            <div class="configurator-row">
                <label for="monitor">Monitor:</label>
                <select id="monitor" name="monitor" class="component-select">
                    <option value="">-- Nessuno --</option>
                    <c:forEach items="${monitors}" var="item"><option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option></c:forEach>
                </select>
                <span class="price-display" id="price-monitor">€0.00</span>
            </div>
            <div class="configurator-row">
                <label for="mouse">Mouse:</label>
                <select id="mouse" name="mouse" class="component-select">
                    <option value="">-- Nessuno --</option>
                    <c:forEach items="${mouses}" var="item"><option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option></c:forEach>
                </select>
                <span class="price-display" id="price-mouse">€0.00</span>
            </div>
            <div class="configurator-row">
                <label for="keyboard">Tastiera:</label>
                <select id="keyboard" name="keyboard" class="component-select">
                    <option value="">-- Nessuna --</option>
                    <c:forEach items="${keyboards}" var="item"><option value="${item.prodottoID}" data-price="${item.prezzo}">${item.nome}</option></c:forEach>
                </select>
                <span class="price-display" id="price-keyboard">€0.00</span>
            </div>

            <!-- Sconto e Prezzo Totale -->
            <div class="configurator-row">
                <label for="sale">Sconto (%):</label>
                <input type="number" step="0.01" id="sale" name="sale" required value="0">
            </div>

            <div class="total-price">
                <strong>Totale: <span id="total-price-value">€0.00</span></strong>
            </div>

            <button type="submit" class="action-btn" style="margin-top: 20px;">Salva la mia Build</button>
        </form>
    </div>


    <!-- Filtri per le Build Esistenti -->
    <div class="filters-container">
        <div class="filter-group">
            <label for="component-filter">Componente Principale</label>
            <select id="component-filter">
                <option value="all">Tutti i componenti</option>
                <option value="cpu">Processore</option>
                <option value="gpu">Scheda Video</option>
            </select>
        </div>
        <div class="filter-group">
            <label for="price-filter">Fascia di Prezzo</label>
            <select id="price-filter">
                <option value="all">Qualsiasi prezzo</option>
                <option value="budget">Budget (fino a 800€)</option>
                <option value="mid">Mid-Range (800€ - 1500€)</option>
                <option value="high">High-End (oltre 1500€)</option>
            </select>
        </div>
        <button class="action-btn filter-btn">Applica Filtri</button>
    </div>

    <!-- Griglia delle Build Pre-configurate -->
    <div class="product-grid">
        <c:forEach items="${builds}" var="build">
            <c:set var="caseImg" value="${caseImages[build.buildID]}" />
            <c:set var="totalPrice" value="${buildPrices[build.buildID]}" />

            <div class="product-card">
                <c:if test="${not empty sessionScope.user}">
                    <c:forEach items="${privateBuildsForUser}" var="privateBuild">
                        <c:if test="${privateBuild.buildID == build.buildID}">
                            <div class="my-build-badge">La Mia Build</div>
                        </c:if>
                    </c:forEach>
                </c:if>

                <div class="product-image">
                    <img src="${pageContext.request.contextPath}/static/${caseImg}" alt="${build.nome}">
                </div>

                <div class="product-info">
                    <h3 class="product-title">${build.nome}</h3>
                    <div class="product-price">
                        <fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="€" />
                    </div>
                    <a href="${pageContext.request.contextPath}/build/details?id=${build.buildID}" class="action-btn view-details-btn">Visualizza Dettagli</a>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {

        // --- Logica per mostrare/nascondere il form di creazione ---
        const toggleBtn = document.getElementById('toggle-form-btn');
        const formContainer = document.getElementById('configurator-form-container');

        toggleBtn.addEventListener('click', function() {
            const isHidden = formContainer.style.display === 'none';
            formContainer.style.display = isHidden ? 'block' : 'none';
            this.textContent = isHidden ? 'Nascondi Configuratore' : 'Crea la Tua Build';
        });

        // --- Logica per il calcolo del prezzo nel configuratore ---
        const componentSelects = document.querySelectorAll('.component-select');
        const totalPriceElem = document.getElementById('total-price-value');

        function updatePrices() {
            let total = 0;
            componentSelects.forEach(select => {
                const selectedOption = select.options[select.selectedIndex];
                const price = parseFloat(selectedOption.getAttribute('data-price')) || 0;
                const priceDisplayId = 'price-' + select.id;
                const priceDisplayElem = document.getElementById(priceDisplayId);
                if (priceDisplayElem) {
                    priceDisplayElem.textContent = '€' + price.toFixed(2);
                }
                total += price;
            });
            totalPriceElem.textContent = '€' + total.toFixed(2);
        }

        componentSelects.forEach(select => {
            select.addEventListener('change', updatePrices);
        });

        // Calcolo iniziale al caricamento della pagina
        updatePrices();
    });
</script>

<%@ include file="../footer.jspf" %>