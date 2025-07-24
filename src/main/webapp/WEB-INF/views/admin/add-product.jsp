<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../header.jspf" %>

<h1>Aggiungi Nuovo Prodotto</h1>
<a href="${pageContext.request.contextPath}/admin/products"> ← Torna alla Lista Prodotti</a>

<%--
    NOTE: This is a highly simplified form. A real-world implementation would use
    JavaScript to dynamically show/hide the specific fields for CPU, GPU, etc.,
    based on the user's selection in the "Categoria" dropdown.
--%>
<form action="${pageContext.request.contextPath}/admin/products/add" method="post" style="max-width: 600px; margin-top: 20px;">
    <h3>Informazioni Base</h3>
    <label for="nome">Nome Prodotto:</label>
    <input type="text" id="nome" name="nome" required>

    <label for="descrizione">Descrizione:</label>
    <input type="text" id="descrizione" name="descrizione" required>

    <label for="prezzo">Prezzo:</label>
    <input type="number" step="0.01" id="prezzo" name="prezzo" required>

    <label for="marca">Marca:</label>
    <input type="text" id="marca" name="marca" required>

    <label for="quantita">Quantità:</label>
    <input type="number" id="quantita" name="quantita" required>

    <hr>
    <h3>Specifiche Categoria (Esempio per CPU)</h3>
    <label for="category">Categoria:</label>
    <select id="category" name="category">
        <option value="CPU">CPU</option>
        <option value="GPU">GPU</option>
        <%-- Add other categories --%>
    </select>

    <%-- These fields would be shown/hidden with JS --%>
    <div id="cpu-fields">
        <p>Compila questi campi se la categoria è CPU.</p>
        <%-- Add inputs for chipset, core, socket, etc. --%>
    </div>

    <button type="submit" style="margin-top: 20px;">Salva Prodotto</button>
</form>

<%@ include file="../footer.jspf" %>
