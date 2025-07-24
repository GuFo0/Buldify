<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<style>
    /* Stili specifici per il configuratore, per mantenerli interni come richiesto */
    .configurator-container {
        max-width: 1200px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .configurator-header {
        text-align: center;
        margin-bottom: 3rem;
    }

    .configurator-title {
        font-size: 2.5rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 1rem;
    }

    .configurator-description {
        color: var(--text-secondary);
        font-size: 1.2rem;
        max-width: 800px;
        margin: 0 auto;
    }

    .build-form {
        background: var(--bg-card);
        border-radius: 16px;
        padding: 30px;
        border: 1px solid var(--border-color);
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
    }

    .build-name-group {
        margin-bottom: 30px;
    }

    .build-name-label {
        display: block;
        margin-bottom: 10px;
        font-weight: 500;
        color: var(--text-secondary);
    }

    .build-name-input {
        width: 100%;
        padding: 14px 18px;
        border-radius: 10px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1.1rem;
        transition: all 0.3s;
    }

    .build-name-input:focus {
        border-color: var(--violet-500);
        box-shadow: 0 0 0 3px rgba(138, 43, 226, 0.2);
        outline: none;
    }

    .configurator-section {
        margin-bottom: 30px;
    }

    .configurator-section .section-title {
        font-size: 1.4rem;
        color: var(--violet-300);
        margin-bottom: 1.5rem;
        padding-bottom: 8px;
        border-bottom: 2px solid var(--violet-700);
    }

    .component-grid {
        display: grid;
        grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
        gap: 20px;
    }

    .component-group {
        background: var(--bg-secondary);
        border-radius: 12px;
        padding: 20px;
        border: 1px solid var(--border-color);
        transition: all 0.3s;
    }

    .component-group:hover {
        border-color: var(--violet-500);
        box-shadow: 0 5px 15px rgba(138, 43, 226, 0.1);
    }

    .component-label {
        display: block;
        margin-bottom: 12px;
        font-weight: 600;
        color: var(--text-secondary);
    }

    .component-select {
        width: 100%;
        padding: 12px 15px;
        border-radius: 10px;
        border: 1px solid var(--border-color);
        background: var(--bg-card);
        color: var(--text-primary);
        font-size: 1rem;
        margin-bottom: 15px;
        transition: all 0.3s;
    }

    .component-select:focus {
        border-color: var(--violet-500);
        box-shadow: 0 0 0 3px rgba(138, 43, 226, 0.2);
        outline: none;
    }

    .component-select:disabled {
        background-color: var(--gray-800);
        cursor: not-allowed;
        opacity: 0.6;
    }

    .price-display {
        text-align: right;
        font-size: 1.2rem;
        font-weight: 700;
        color: var(--violet-300);
    }

    .total-section {
        background: var(--bg-secondary);
        border-radius: 12px;
        padding: 25px;
        border: 2px solid var(--violet-700);
        margin-top: 30px;
        text-align: center;
    }

    .total-label {
        font-size: 1.3rem;
        color: var(--text-secondary);
        margin-bottom: 10px;
    }

    .total-price-value {
        font-size: 2.5rem;
        font-weight: 800;
        color: var(--violet-300);
        margin-bottom: 20px;
    }

    /* Stile base per il bottone, necessario per .save-build-btn */
    .btn {
        display: inline-flex;
        align-items: center;
        justify-content: center;
        gap: 8px;
        padding: 14px 28px;
        background: var(--violet-600);
        color: white;
        border-radius: 10px;
        font-weight: 600;
        text-decoration: none;
        border: none;
        cursor: pointer;
        transition: all 0.3s ease;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .save-build-btn {
        padding: 16px 40px;
        font-size: 1.2rem;
        /* Eredita da .btn e aggiunge/sovrascrive */
    }

    @media (max-width: 768px) {
        .component-grid {
            grid-template-columns: 1fr;
        }
    }
</style>

<%--
    1. Logica per determinare se siamo in modalità "Modifica" o "Crea".
--%>
<c:set var="isEditMode" value="${not empty buildToEdit}" />

<div class="configurator-container">
    <div class="configurator-header">
        <%-- 2. Titolo dinamico --%>
        <c:if test="${isEditMode}">
            <h1 class="configurator-title">Modifica la Tua Build</h1>
            <p class="configurator-description">Aggiorna i componenti della tua configurazione personalizzata.</p>
        </c:if>
        <c:if test="${not isEditMode}">
            <h1 class="configurator-title">Crea la Tua Build</h1>
            <p class="configurator-description">Costruisci il PC perfetto per le tue esigenze con il nostro configuratore avanzato.</p>
        </c:if>
    </div>

    <%-- 3. Action del form dinamica --%>
    <form action="${pageContext.request.contextPath}/build/${isEditMode ? 'edit' : 'create'}" method="post" class="build-form">
        <c:if test="${isEditMode}">
            <input type="hidden" name="buildId" value="${buildToEdit.buildID}">
        </c:if>

        <div class="build-name-group">
            <label for="buildName" class="build-name-label">Nome della tua Build:</label>
            <input type="text" id="buildName" name="buildName" class="build-name-input" required value="${buildToEdit.nome}" placeholder="Es. La mia postazione da gaming">
        </div>

        <div class="configurator-section">
            <h2 class="section-title">Componenti Principali</h2>
            <div class="component-grid">
                <%-- CPU --%>
                <div class="component-group">
                    <label for="cpu" class="component-label">Processore (CPU):</label>
                    <select id="cpu" name="cpu" class="component-select" required>
                        <option value="">-- Seleziona una CPU --</option>
                        <c:forEach items="${cpus}" var="item">
                            <%-- CORREZIONE: Usiamo item.prodotto.* per i dati base --%>
                            <option value="${item.prodotto.prodottoID}"
                                    data-price="${item.prodotto.prezzo}"
                                    data-socket="${item.socket}"
                                    <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.cpuID}">selected</c:if>>
                                ${item.prodotto.nome}
                            </option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-cpu">€0.00</div>
                </div>

                <%-- Motherboard --%>
                <div class="component-group">
                    <label for="mobo" class="component-label">Scheda Madre:</label>
                    <select id="mobo" name="mobo" class="component-select" required
                            <c:if test="${isEditMode}">data-selected-id="${buildToEdit.schedaMadreID}"</c:if>
                            disabled>
                        <option value="">-- Prima seleziona una CPU --</option>
                        <c:if test="${isEditMode}">
                             <c:forEach items="${mobos}" var="item">
                                <option value="${item.prodotto.prodottoID}"
                                        data-price="${item.prodotto.prezzo}"
                                        data-formato="${item.formato}"
                                        <c:if test="${item.prodotto.prodottoID == buildToEdit.schedaMadreID}">selected</c:if>>
                                    ${item.prodotto.nome}
                                </option>
                            </c:forEach>
                        </c:if>
                    </select>
                    <div class="price-display" id="price-mobo">€0.00</div>
                </div>

                <%-- GPU --%>
                <div class="component-group">
                    <label for="gpu" class="component-label">Scheda Video (GPU):</label>
                    <select id="gpu" name="gpu" class="component-select" required>
                        <option value="">-- Seleziona una GPU --</option>
                        <c:forEach items="${gpus}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.gpuID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-gpu">€0.00</div>
                </div>

                <%-- RAM --%>
                <div class="component-group">
                    <label for="ram" class="component-label">Memoria (RAM):</label>
                    <select id="ram" name="ram" class="component-select" required>
                        <option value="">-- Seleziona la RAM --</option>
                        <c:forEach items="${rams}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.ramID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-ram">€0.00</div>
                </div>

                <%-- Archiviazione --%>
                <div class="component-group">
                    <label for="storage" class="component-label">Archiviazione:</label>
                    <select id="storage" name="storage" class="component-select" required>
                        <option value="">-- Seleziona un'archiviazione --</option>
                        <c:forEach items="${storage}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.archiviazioneID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-storage">€0.00</div>
                </div>

                <%-- Case --%>
                <div class="component-group">
                    <label for="casepc" class="component-label">Case PC:</label>
                    <select id="casepc" name="casepc" class="component-select" required
                            <c:if test="${isEditMode}">data-selected-id="${buildToEdit.casePcID}"</c:if>
                            disabled>
                        <option value="">-- Prima seleziona una Scheda Madre --</option>
                         <c:if test="${isEditMode}">
                             <c:forEach items="${cases}" var="item">
                                <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${item.prodotto.prodottoID == buildToEdit.casePcID}">selected</c:if>>${item.prodotto.nome}</option>
                            </c:forEach>
                        </c:if>
                    </select>
                    <div class="price-display" id="price-casepc">€0.00</div>
                </div>

                <%-- PSU --%>
                <div class="component-group">
                    <label for="psu" class="component-label">Alimentatore (PSU):</label>
                    <select id="psu" name="psu" class="component-select" required>
                        <option value="">-- Seleziona la PSU --</option>
                        <c:forEach items="${psus}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.psuID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-psu">€0.00</div>
                </div>
            </div>
        </div>

        <div class="configurator-section">
            <h2 class="section-title">Periferiche (Opzionali)</h2>
            <div class="component-grid">
                <%-- Monitor --%>
                <div class="component-group">
                    <label for="monitor" class="component-label">Monitor:</label>
                    <select id="monitor" name="monitor" class="component-select">
                        <option value="">-- Nessun monitor --</option>
                        <c:forEach items="${monitors}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.monitorID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-monitor">€0.00</div>
                </div>

                <%-- Tastiera --%>
                <div class="component-group">
                    <label for="keyboard" class="component-label">Tastiera:</label>
                    <select id="keyboard" name="keyboard" class="component-select">
                        <option value="">-- Nessuna tastiera --</option>
                        <c:forEach items="${keyboards}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.tastieraID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-keyboard">€0.00</div>
                </div>

                <%-- Mouse --%>
                <div class="component-group">
                    <label for="mouse" class="component-label">Mouse:</label>
                    <select id="mouse" name="mouse" class="component-select">
                        <option value="">-- Nessun mouse --</option>
                        <c:forEach items="${mouses}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.mouseID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-mouse">€0.00</div>
                </div>

                <%-- Cuffie --%>
                <div class="component-group">
                    <label for="headset" class="component-label">Cuffie:</label>
                    <select id="headset" name="headset" class="component-select">
                        <option value="">-- Nessun paio di cuffie --</option>
                        <c:forEach items="${headsets}" var="item">
                            <option value="${item.prodotto.prodottoID}" data-price="${item.prodotto.prezzo}" <c:if test="${isEditMode && item.prodotto.prodottoID == buildToEdit.cuffieID}">selected</c:if>>${item.prodotto.nome}</option>
                        </c:forEach>
                    </select>
                    <div class="price-display" id="price-headset">€0.00</div>
                </div>
            </div>
        </div>

        <div class="total-section">
            <div class="total-label">Totale della tua build:</div>
            <div class="total-price-value" id="total-price-value">€0.00</div>
            <button type="submit" class="btn save-build-btn">
                <c:if test="${isEditMode}">Salva Modifiche</c:if>
                <c:if test="${not isEditMode}">Salva la mia Build</c:if>
            </button>
        </div>
    </form>
</div>

<%--
    5. Avvio dello script JS, passando i dati per la preselezione se siamo in modalità modifica.
--%>
<script src="${pageContext.request.contextPath}/static/js/configurator.js"></script>
<script>
    document.addEventListener('DOMContentLoaded', function() {
        // Crea un oggetto per i dati di modifica solo se siamo in modalità edit
        let buildToEditData = null;
        <c:if test="${isEditMode}">
            buildToEditData = {
                cpu: ${buildToEdit.cpuID},
                mobo: ${buildToEdit.schedaMadreID},
                casepc: ${buildToEdit.casePcID}
                // Aggiungi altri ID se hai altre cascate di compatibilità
            };
        </c:if>

        // Chiama la funzione di inizializzazione passando il contextPath e i dati (che possono essere null)
        initializeConfigurator('${pageContext.request.contextPath}', buildToEditData);
    });
</script>

<%@ include file="footer.jspf" %>