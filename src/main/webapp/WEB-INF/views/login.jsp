<%@ include file="header.jspf" %>


<div class="auth-header">
    <h1 class="auth-title">Accesso Utente</h1>
    <p class="auth-subtitle">Accedi al tuo account o registrati per iniziare a costruire il tuo PC dei sogni</p>
</div>

<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
<div class="error-message">
    <%= error %>
</div>
<%
    }
%>

<div class="auth-container">
    <div class="auth-form-container">
        <div class="auth-form-header">
            <h2>Accedi al tuo account</h2>
            <p>Inserisci le tue credenziali per accedere</p>
        </div>

        <form action="auth" method="post" class="auth-form">
            <input type="hidden" name="action" value="login">

            <div class="form-group">
                <label for="login-email">Email</label>
                <input type="email" id="login-email" name="email" required placeholder="esempio@email.com">
            </div>

            <div class="form-group">
                <label for="login-password">Password</label>
                <input type="password" id="login-password" name="password" required placeholder="La tua password">
            </div>

            <button type="submit" class="auth-btn">Accedi</button>
        </form>
    </div>

    <div class="form-divider"></div>

    <div class="auth-form-container">
        <div class="auth-form-header">
            <h2>Crea un nuovo account</h2>
            <p>Registrati per accedere a tutti i vantaggi</p>
        </div>

        <form action="auth" method="post" class="auth-form">
            <input type="hidden" name="action" value="register">

            <div class="form-group">
                <label for="reg-nome">Nome</label>
                <input type="text" id="reg-nome" name="nome" required placeholder="Il tuo nome">
            </div>

            <div class="form-group">
                <label for="reg-cognome">Cognome</label>
                <input type="text" id="reg-cognome" name="cognome" required placeholder="Il tuo cognome">
            </div>

            <div class="form-group">
                <label for="reg-telefono">Telefono</label>
                <input type="text" id="reg-telefono" name="telefono" required placeholder="Il tuo numero di telefono">
            </div>

            <div class="form-group">
                <label for="reg-indirizzo">Indirizzo</label>
                <input type="text" id="reg-indirizzo" name="indirizzo" required placeholder="Il tuo indirizzo">
            </div>

            <div class="form-group">
                <label for="reg-cap">CAP</label>
                <input type="text" id="reg-cap" name="cap" required placeholder="Il CAP del tuo paese">
            </div>

            <div class="form-group">
                <label for="reg-email">Email</label>
                <input type="email" id="reg-email" name="email" required placeholder="esempio@email.com">
            </div>

            <div class="form-group">
                <label for="reg-password">Password</label>
                <input type="password" id="reg-password" name="password" required placeholder="Crea una password sicura">
            </div>

            <button type="submit" class="auth-btn">Registrati</button>
        </form>
    </div>
</div>

<%@ include file="footer.jspf" %>