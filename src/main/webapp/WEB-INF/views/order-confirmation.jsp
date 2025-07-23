<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>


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