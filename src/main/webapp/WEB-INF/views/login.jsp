<%@ include file="header.jspf" %>

<h1>Accesso Utente</h1>

<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
    <p style="color: red;"><%= error %></p>
<%
    }
%>

<div class="form-container">
    <div>
        <h2>Login</h2>
        <form action="auth" method="post">
            <input type="hidden" name="action" value="login">
            <label for="login-email">Email:</label>
            <input type="email" id="login-email" name="email" required>
            <label for="login-password">Password:</label>
            <input type="password" id="login-password" name="password" required>
            <button type="submit">Accedi</button>
        </form>
    </div>
    <div>
        <h2>Registrazione</h2>
        <form action="auth" method="post">
            <input type="hidden" name="action" value="register">
            <label for="reg-nome">Nome:</label>
            <input type="text" id="reg-nome" name="nome" required>
            <label for="reg-cognome">Cognome:</label>
            <input type="text" id="reg-cognome" name="cognome" required>
            <label for="reg-email">Email:</label>
            <input type="email" id="reg-email" name="email" required>
            <label for="reg-password">Password:</label>
            <input type="password" id="reg-password" name="password" required>
            <button type="submit">Registrati</button>
        </form>
    </div>
</div>

<%@ include file="footer.jspf" %>