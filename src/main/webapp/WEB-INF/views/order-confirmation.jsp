<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="header.jspf" %>

<div style="text-align: center; padding: 50px 20px; background-color: #fff; border-radius: 8px; max-width: 600px; margin: 40px auto; border: 1px solid #ddd;">

    <%-- Icona di successo (opzionale, ma carina) --%>
    <svg xmlns="http://www.w3.org/2000/svg" width="80" height="80" fill="#28a745" class="bi bi-check-circle-fill" viewBox="0 0 16 16">
        <path d="M16 8A8 8 0 1 1 0 8a8 8 0 0 1 16 0zm-3.97-3.03a.75.75 0 0 0-1.08.022L7.477 9.417 5.384 7.323a.75.75 0 0 0-1.06 1.06L6.97 11.03a.75.75 0 0 0 1.079-.02l3.992-4.99a.75.75 0 0 0-.01-1.05z"/>
    </svg>

    <h1 style="margin-top: 20px;">Grazie per il tuo ordine!</h1>

    <p style="font-size: 1.2em; color: #555;">
        Il tuo ordine è stato ricevuto e verrà elaborato al più presto.
    </p>

    <p style="font-size: 1.1em; margin-top: 30px;">
        Il tuo numero d'ordine è:
        <strong style="color: #007bff; font-size: 1.2em;">#<c:out value="${confirmedOrderId}"/></strong>
    </p>

    <div style="margin-top: 40px;">
        <a href="${pageContext.request.contextPath}/" class="button">Torna alla Home</a>
        <a href="${pageContext.request.contextPath}/account" class="button" style="background-color: #6c757d; margin-left: 10px;">Vedi i miei ordini</a>
    </div>

</div>

<%@ include file="footer.jspf" %>