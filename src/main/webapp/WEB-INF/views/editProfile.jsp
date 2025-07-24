<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.bean.Cliente" %>
<%@ include file="header.jspf" %>

<%
    Cliente user = (Cliente) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/auth");
        return;
    }
%>



<div class="account-container">
    <div class="edit-profile-container">
        <h1 class="edit-profile-title">Modifica Profilo</h1>

        <div class="form-group full-width password-change-section">
            <h3 style="color: var(--primary-purple); margin-bottom: 1rem; border-bottom: 1px solid var(--border-color); padding-bottom: 0.5rem;">Cambio Password</h3>

            <div class="form-group">
                <label for="currentPassword">Password Attuale</label>
                <input type="password" id="currentPassword" name="currentPassword" placeholder="Inserisci la password attuale">
            </div>

            <div class="form-group">
                <label for="newPassword">Nuova Password</label>
                <input type="password" id="newPassword" name="newPassword" placeholder="Inserisci la nuova password">
            </div>

            <div class="form-group">
                <label for="confirmPassword">Conferma Nuova Password</label>
                <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Conferma la nuova password">
            </div>
        </div>

        <form action="${pageContext.request.contextPath}/account" method="post" class="edit-profile-form">
            <input type="hidden" name="action" value="updateProfile">

            <div class="form-group">
                <label for="username">Nome</label>
                <input type="text" id="username" name="username" value="<%= user.getNome() %>" required>
            </div>

            <div class="form-group">
                <label for="cognome">Cognome</label>
                <input type="text" id="cognome" name="cognome" value="<%= user.getCognome() %>" required>
            </div>

            <div class="form-group full-width">
                <label for="email">Email</label>
                <input type="email" id="email" name="email" value="<%= user.getEmail() %>" required>
            </div>

            <div class="form-group">
                <label for="telefono">Telefono</label>
                <input type="tel" id="telefono" name="telefono" value="<%= user.getTelefono() %>">
            </div>

            <div class="form-group full-width">
                <label for="indirizzo">Indirizzo</label>
                <input type="text" id="indirizzo" name="indirizzo" value="<%= user.getIndirizzo() %>">
            </div>

            <div class="form-group">
                <label for="cap">CAP</label>
                <input type="text" id="cap" name="cap" value="<%= user.getCap() %>">
            </div>

            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/account" class="btn btn-cancel">Annulla</a>
                <button type="submit" class="btn">Salva Modifiche</button>
            </div>
        </form>
    </div>
</div>

<%@ include file="footer.jspf" %>