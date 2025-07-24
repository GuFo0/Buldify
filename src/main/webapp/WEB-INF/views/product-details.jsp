<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<%-- Lo stile CSS rimane invariato, ma ho aggiunto la classe per la tabella delle specifiche --%>
<style>
    .product-details-container {
        max-width: 1200px;
        margin: 3rem auto;
        padding: 0 20px;
        display: flex;
        gap: 40px;
        background: var(--bg-card);
        border-radius: 16px;
        padding: 30px;
        border: 1px solid var(--border-color);
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
    }
    .product-details-image {
        flex: 1;
        display: flex;
        justify-content: center;
        align-items: center;
        background: linear-gradient(45deg, var(--gray-800), var(--gray-850));
        border-radius: 12px;
        padding: 20px;
    }
    .product-details-image img {
        max-width: 100%;
        max-height: 400px;
        object-fit: contain;
    }
    .product-details-info {
        flex: 1;
        padding: 20px;
    }
    .product-details-info h1 {
        font-size: 2.2rem;
        margin-bottom: 0.5rem;
        color: var(--text-primary);
    }
    .product-details-info p {
        color: var(--text-secondary);
        line-height: 1.7;
        margin-bottom: 1rem;
    }
    .product-details-info p strong {
        color: var(--violet-300);
    }
    .price {
        font-size: 2rem;
        font-weight: 700;
        color: var(--violet-300);
        margin: 1.5rem 0;
    }
    .product-details-info form {
        margin-top: 2rem;
    }
    .product-details-info label {
        display: block;
        margin-bottom: 8px;
        font-weight: 500;
        color: var(--text-secondary);
    }
    .quantity-selector {
        display: flex;
        align-items: center;
        gap: 5px;
        margin-bottom: 20px;
    }
    .quantity-btn {
        width: 40px;
        height: 40px;
        display: flex;
        align-items: center;
        justify-content: center;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 8px;
        font-size: 1.2rem;
        font-weight: bold;
        cursor: pointer;
        transition: all 0.3s;
    }
    .quantity-btn:hover {
        background: var(--violet-500);
    }
    .quantity-input {
        width: 70px;
        padding: 10px;
        border-radius: 8px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1.1rem;
        text-align: center;
        -moz-appearance: textfield;
    }
    .quantity-input::-webkit-outer-spin-button,
    .quantity-input::-webkit-inner-spin-button {
        -webkit-appearance: none;
        margin: 0;
    }
    .add-to-cart-btn {
        padding: 14px 30px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        display: inline-flex;
        align-items: center;
        gap: 10px;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }
    .add-to-cart-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }
    .specs-table {
        width: 100%;
        margin-top: 1.5rem;
        border-collapse: collapse;
    }
    .specs-table td {
        padding: 8px 0;
        border-bottom: 1px solid var(--border-color);
    }
    .specs-table td:first-child {
        font-weight: 600;
        color: var(--text-secondary);
        width: 150px;
    }
    @media (max-width: 768px) {
        .product-details-container {
            flex-direction: column;
        }
    }
</style>

<%--
    La variabile 'product' ora è un ProdottoDettagliatoDTO.
    Accediamo ai dati base tramite 'product.prodotto.*'
    e ai dettagli specifici direttamente tramite 'product.*'
--%>
<div class="product-details-container">
    <div class="product-details-image">
        <img src="${pageContext.request.contextPath}/static/${product.prodotto.immaginePath}" alt="${product.prodotto.nome}">
    </div>
    <div class="product-details-info">
        <h1><c:out value="${product.prodotto.nome}"/></h1>
        <p><strong>Marca:</strong> <c:out value="${product.prodotto.marca}"/></p>
        <p><c:out value="${product.prodotto.descrizione}"/></p>

        <p class="price"><fmt:formatNumber value="${product.prodotto.prezzo}" type="currency" currencySymbol="€" /></p>

        <h3>Specifiche Tecniche</h3>
        <table class="specs-table">
            <tbody>
                <%-- Dettagli CPU --%>
                <c:if test="${product.categoriaHardware == 'CPU'}">
                    <tr><td>Socket</td><td><c:out value="${product.socket}"/></td></tr>
                    <tr><td>Core</td><td><c:out value="${product.core}"/></td></tr>
                    <tr><td>Frequenza</td><td><c:out value="${product.frequenzaGHz}"/> GHz</td></tr>
                    <tr><td>Chipset</td><td><c:out value="${product.chipset}"/></td></tr>
                    <tr><td>Cache</td><td><c:out value="${product.cache}"/> MB</td></tr>
                </c:if>

                <%-- Dettagli GPU --%>
                <c:if test="${product.categoriaHardware == 'GPU'}">
                    <tr><td>Memoria VRAM</td><td><c:out value="${product.vramGB}"/> GB</td></tr>
                    <tr><td>Numero Core</td><td><c:out value="${product.numeroCore}"/></td></tr>
                </c:if>

                <%-- Dettagli RAM --%>
                <c:if test="${product.categoriaHardware == 'RAM'}">
                    <tr><td>Tipo</td><td><c:out value="${product.ramTipo}"/></td></tr>
                    <tr><td>Dimensione</td><td><c:out value="${product.dimensioneGB}"/> GB</td></tr>
                    <tr><td>Frequenza</td><td><c:out value="${product.frequenzaMHz}"/> MHz</td></tr>
                </c:if>

                <%-- Dettagli PSU --%>
                <c:if test="${product.categoriaHardware == 'PSU'}">
                    <tr><td>Potenza</td><td><c:out value="${product.potenzaWatt}"/> W</td></tr>
                    <tr><td>Certificazione</td><td><c:out value="${product.certificazione}"/></td></tr>
                </c:if>

                <%-- Dettagli Scheda Madre --%>
                <c:if test="${product.categoriaHardware == 'SchedaMadre'}">
                    <tr><td>Socket</td><td><c:out value="${product.socket}"/></td></tr>
                    <tr><td>Formato</td><td><c:out value="${product.formato}"/></td></tr>
                </c:if>

                <%-- Dettagli Case PC --%>
                <c:if test="${product.categoriaHardware == 'CasePC'}">
                    <tr><td>Formato</td><td><c:out value="${product.formato}"/></td></tr>
                    <tr><td>RGB</td><td>${product.isRGB() ? 'Sì' : 'No'}</td></tr>
                </c:if>

                <%-- Dettagli Archiviazione --%>
                <c:if test="${product.categoriaHardware == 'Archiviazione'}">
                    <tr><td>Tipo</td><td><c:out value="${product.archiviazioneTipo}"/></td></tr>
                    <tr><td>Capacità</td><td><c:out value="${product.capacitaGB}"/> GB</td></tr>
                    <tr><td>Velocità</td><td><c:out value="${product.velocitaMbs}"/> MB/s</td></tr>
                </c:if>

                <%-- Dettagli Mouse --%>
                <c:if test="${product.categoriaPeriferica == 'Mouse'}">
                    <tr><td>DPI</td><td><c:out value="${product.dpi}"/></td></tr>
                    <tr><td>Tasti</td><td><c:out value="${product.tasti}"/></td></tr>
                </c:if>

                <%-- Dettagli Tastiera --%>
                <c:if test="${product.categoriaPeriferica == 'Tastiera'}">
                    <tr><td>Taglia</td><td><c:out value="${product.taglia}"/></td></tr>
                    <tr><td>Tipo</td><td><c:out value="${product.tastieraTipo}"/></td></tr>
                </c:if>

                <%-- Dettagli Monitor --%>
                <c:if test="${product.categoriaPeriferica == 'Monitor'}">
                    <tr><td>Dimensioni</td><td><c:out value="${product.dimensioneInch}"/>"</td></tr>
                    <tr><td>Risoluzione</td><td><c:out value="${product.risoluzione}"/></td></tr>
                    <tr><td>Frequenza</td><td><c:out value="${product.frequenzaHz}"/> Hz</td></tr>
                </c:if>

                <%-- Dettagli Cuffie --%>
                <c:if test="${product.categoriaPeriferica == 'Cuffie'}">
                    <tr><td>Tipo</td><td><c:out value="${product.cuffieTipo}"/></td></tr>
                </c:if>
            </tbody>
        </table>

        <form action="${pageContext.request.contextPath}/cart" method="post">
            <input type="hidden" name="action" value="add">
            <input type="hidden" name="productId" value="${product.prodotto.prodottoID}">
            <label for="quantity">Quantità:</label>
            <div class="quantity-selector">
                <button type="button" class="quantity-btn minus">-</button>
                <input type="number" id="quantity" name="quantity" value="1" min="1" class="quantity-input">
                <button type="button" class="quantity-btn plus">+</button>
            </div>
            <button type="submit" class="add-to-cart-btn">Aggiungi al Carrello</button>
        </form>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const quantityInput = document.getElementById('quantity');
        const minusBtn = document.querySelector('.quantity-btn.minus');
        const plusBtn = document.querySelector('.quantity-btn.plus');

        minusBtn.addEventListener('click', function() {
            let currentValue = parseInt(quantityInput.value);
            if (currentValue > 1) {
                quantityInput.value = currentValue - 1;
            }
        });

        plusBtn.addEventListener('click', function() {
            let currentValue = parseInt(quantityInput.value);
            quantityInput.value = currentValue + 1;
        });
    });
</script>

<%@ include file="footer.jspf" %>