<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<style>
    .build-details-container {
        max-width: 1200px;
        margin: 2rem auto;
        padding: 0 20px;
        display: flex;
        gap: 40px;
    }

    .build-image {
        flex: 1;
        background: var(--bg-card);
        border-radius: 16px;
        padding: 30px;
        border: 1px solid var(--border-color);
        display: flex;
        align-items: center;
        justify-content: center;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
        max-height: 500px;
    }

    .build-image img {
        max-width: 100%;
        max-height: 100%;
        object-fit: contain;
        border-radius: 8px;
    }

    .build-info {
        flex: 2;
    }

    .build-title {
        font-size: 2.5rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 0.5rem;
    }

    .build-price {
        font-size: 2.2rem;
        font-weight: 700;
        color: var(--violet-300);
        margin: 1.5rem 0;
    }

    .components-section {
        background: var(--bg-card);
        border-radius: 16px;
        padding: 25px;
        border: 1px solid var(--border-color);
        margin-bottom: 2rem;
    }

    .section-title {
        font-size: 1.8rem;
        color: var(--violet-300);
        margin-bottom: 1.5rem;
        padding-bottom: 10px;
        border-bottom: 2px solid var(--violet-700);
    }

    .component-list {
        list-style: none;
        padding: 0;
        display: grid;
        grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
        gap: 15px;
    }

    .component-item {
        display: flex;
        justify-content: space-between;
        padding: 15px;
        border-radius: 10px;
        background: var(--bg-secondary);
        border: 1px solid var(--border-color);
        transition: all 0.3s;
    }

    .component-item:hover {
        border-color: var(--violet-500);
        box-shadow: 0 5px 15px rgba(138, 43, 226, 0.1);
    }

    .component-name {
        font-weight: 600;
        color: var(--text-secondary);
    }

    .component-value {
        color: var(--text-primary);
    }

    .component-value a {
        color: var(--violet-300);
        text-decoration: none;
        transition: all 0.3s;
    }

    .component-value a:hover {
        color: var(--violet-200);
        text-decoration: underline;
    }

    .action-buttons {
        display: flex;
        flex-wrap: wrap;
        gap: 15px;
        margin-top: 30px;
    }

    .action-btn {
        padding: 14px 25px;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1rem;
        cursor: pointer;
        transition: all 0.3s;
        text-decoration: none;
        display: inline-flex;
        align-items: center;
        gap: 8px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
    }

    .copy-btn {
        background: var(--violet-600);
        color: white;
        border: none;
    }

    .copy-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .edit-btn {
        background: var(--violet-700);
        color: white;
        border: none;
    }

    .edit-btn:hover {
        background: var(--violet-600);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .delete-btn {
        background: rgba(220, 53, 69, 0.2);
        color: #ff6b6b;
        border: 1px solid rgba(220, 53, 69, 0.5);
    }

    .delete-btn:hover {
        background: rgba(220, 53, 69, 0.3);
    }

    .add-to-cart-btn {
        background: var(--violet-600);
        color: white;
        border: none;
    }

    .add-to-cart-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    @media (max-width: 992px) {
        .build-details-container {
            flex-direction: column;
        }

        .component-list {
            grid-template-columns: 1fr;
        }
    }
</style>

<%-- Retrieve the case product from the components map to get its image --%>
<c:set var="caseProduct" value="${components['CasePC']}" />

<div class="build-details-container">
    <div class="build-image">
        <img src="${pageContext.request.contextPath}/static/${caseProduct.immaginePath}" alt="Immagine del case">
    </div>

    <div class="build-info">
        <h1 class="build-title">${build.nome}</h1>

        <%-- Calculate total price --%>
        <c:set var="totalPrice" value="0" />
        <c:forEach items="${components.values()}" var="component">
            <c:set var="totalPrice" value="${totalPrice + component.prezzo}" />
        </c:forEach>
        <p class="build-price"><fmt:formatNumber value="${totalPrice}" type="currency" currencySymbol="€" /></p>

        <div class="components-section">
            <h2 class="section-title">Componenti</h2>
            <ul class="component-list">
                <c:forEach items="${components}" var="entry">
                    <li class="component-item">
                        <span class="component-name">${entry.key}:</span>
                        <span class="component-value">
                            <a href="${pageContext.request.contextPath}/product-details?id=${entry.value.prodottoID}">
                                    ${entry.value.nome}
                            </a>
                        </span>
                    </li>
                </c:forEach>
            </ul>
        </div>

        <div class="action-buttons">
            <%-- The "Copy" button is available to any logged-in user --%>
            <c:if test="${not empty sessionScope.user}">
                <form action="${pageContext.request.contextPath}/build/copy" method="post">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="action-btn copy-btn">
                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                            <rect x="9" y="9" width="13" height="13" rx="2" ry="2"></rect>
                            <path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"></path>
                        </svg>
                        Copia Build
                    </button>
                </form>
            </c:if>

            <%-- "Edit" and "Delete" buttons are only shown if this is a private build AND the current user is the owner --%>
            <c:if test="${not empty buildPrivata && sessionScope.user.clienteID == buildPrivata.clienteID}">
                <a href="#" class="action-btn edit-btn">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
                        <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
                    </svg>
                    Modifica
                </a>

                <form action="${pageContext.request.contextPath}/build/delete" method="post"
                      onsubmit="return confirm('Sei sicuro di voler eliminare questa build?');">
                    <input type="hidden" name="buildId" value="${build.buildID}">
                    <button type="submit" class="action-btn delete-btn">
                        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                            <polyline points="3 6 5 6 21 6"></polyline>
                            <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
                        </svg>
                        Elimina
                    </button>
                </form>
            </c:if>

            <form action="${pageContext.request.contextPath}/build-to-cart" method="post">
                <input type="hidden" name="buildId" value="${build.buildID}">
                <button type="submit" class="action-btn add-to-cart-btn">
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <circle cx="9" cy="21" r="1"></circle>
                        <circle cx="20" cy="21" r="1"></circle>
                        <path d="M1 1h4l2.68 13.39a2 2 0 0 0 2 1.61h9.72a2 2 0 0 0 2-1.61L23 6H6"></path>
                    </svg>
                    Aggiungi al Carrello
                </button>
            </form>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>