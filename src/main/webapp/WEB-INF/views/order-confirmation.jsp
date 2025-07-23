<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<style>
    /*
     * STILI PER LA PAGINA DI CONFERMA ORDINE
    */
    .confirmation-container {
        max-width: 600px;
        margin: 4rem auto;
        padding: 50px 30px;

        /* Stili ripresi dalle altre card del sito */
        background: var(--bg-card);
        border: 1px solid var(--border-color);
        border-radius: 16px;
        box-shadow: 0 8px 30px rgba(0, 0, 0, 0.2);

        text-align: center;
        display: flex;
        flex-direction: column;
        align-items: center;
    }

    .confirmation-icon {
        width: 80px;
        height: 80px;
        color: var(--violet-400); /* Colore del tema per l'icona */
    }

    .confirmation-title {
        font-size: 2.5rem;
        font-weight: 800;
        margin-top: 20px;

        /* Gradiente viola per il titolo, come nel resto del sito */
        background: linear-gradient(to right, var(--violet-300), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
    }

    .confirmation-text {
        font-size: 1.2rem;
        line-height: 1.7;
        color: var(--text-secondary);
        margin-top: 1rem;
        max-width: 90%;
    }

    .order-id-section {
        font-size: 1.1em;
        margin-top: 30px;
        color: var(--text-secondary);
    }

    .order-id-value {
        display: block;
        margin-top: 8px;
        font-size: 1.4em;
        font-weight: 700;
        color: var(--violet-300); /* Evidenzia il numero d'ordine */
    }

    .confirmation-actions {
        margin-top: 40px;
        display: flex;
        gap: 1rem;
        justify-content: center;
        flex-wrap: wrap; /* Assicura che i bottoni vadano a capo su schermi piccoli */
    }

    /*
     * Per i bottoni, ricicliamo le classi .btn e .btn-outline
     * che dovrebbero essere già definite nel tuo style.css principale.
     * Le includo qui per completezza nel caso non lo fossero.
    */
    .btn {
        display: inline-flex;
        align-items: center;
        justify-content: center;
        gap: 8px;
        padding: 12px 28px;
        background: var(--violet-600);
        color: white;
        border-radius: 10px;
        font-weight: 600;
        text-decoration: none;
        border: none;
        cursor: pointer;
        transition: all 0.3s ease;
    }

    .btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
    }

    .btn-outline {
        background: transparent;
        border: 2px solid var(--violet-500);
        color: var(--violet-300);
    }

    .btn-outline:hover {
        background: rgba(138, 43, 226, 0.15);
        color: var(--violet-200);
    }
</style>

<div class="confirmation-container">

    <svg xmlns="http://www.w3.org/2000/svg" fill="currentColor" class="confirmation-icon" viewBox="0 0 16 16">
        <path d="M16 8A8 8 0 1 1 0 8a8 8 0 0 1 16 0zm-3.97-3.03a.75.75 0 0 0-1.08.022L7.477 9.417 5.384 7.323a.75.75 0 0 0-1.06 1.06L6.97 11.03a.75.75 0 0 0 1.079-.02l3.992-4.99a.75.75 0 0 0-.01-1.05z"/>
    </svg>

    <h1 class="confirmation-title">Grazie per il tuo ordine!</h1>

    <p class="confirmation-text">
        Il tuo ordine è stato ricevuto e verrà elaborato al più presto.
    </p>

    <p class="order-id-section">
        Il tuo numero d'ordine è:
        <strong class="order-id-value">#<c:out value="${confirmedOrderId}"/></strong>
    </p>

    <div class="confirmation-actions">
        <a href="${pageContext.request.contextPath}/" class="btn">Torna alla Home</a>
        <a href="${pageContext.request.contextPath}/account" class="btn btn-outline">Vedi i miei ordini</a>
    </div>

</div>

<%@ include file="footer.jspf" %>