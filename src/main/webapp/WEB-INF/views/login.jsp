<%@ include file="header.jspf" %>

<style>
    .auth-container {
        max-width: 1200px;
        margin: 3rem auto;
        padding: 0 20px;
        display: flex;
        gap: 40px;
    }

    .auth-header {
        text-align: center;
        margin-bottom: 3rem;
    }

    .auth-title {
        font-size: 2.8rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 1rem;
    }

    .auth-subtitle {
        color: var(--text-secondary);
        font-size: 1.2rem;
        max-width: 600px;
        margin: 0 auto;
    }

    .auth-form-container {
        flex: 1;
        background: var(--bg-card);
        border-radius: 16px;
        padding: 2.5rem;
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
        border: 1px solid var(--violet-700);
    }

    .auth-form-header {
        margin-bottom: 2rem;
        text-align: center;
    }

    .auth-form-header h2 {
        font-size: 2rem;
        color: var(--violet-300);
        margin-bottom: 0.5rem;
    }

    .auth-form-header p {
        color: var(--text-secondary);
    }

    .auth-form {
        display: flex;
        flex-direction: column;
        gap: 20px;
    }

    .form-group {
        display: flex;
        flex-direction: column;
        gap: 8px;
    }

    .form-group label {
        color: var(--text-secondary);
        font-weight: 500;
    }

    .form-group input {
        padding: 14px 18px;
        border-radius: 10px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1rem;
        transition: all 0.3s;
    }

    .form-group input:focus {
        border-color: var(--violet-500);
        box-shadow: 0 0 0 3px rgba(138, 43, 226, 0.2);
        outline: none;
    }

    .auth-btn {
        padding: 16px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        margin-top: 10px;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .auth-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .error-message {
        background: rgba(226, 67, 67, 0.15);
        border: 1px solid rgba(226, 67, 67, 0.5);
        color: #ff6b6b;
        padding: 15px;
        border-radius: 10px;
        margin-bottom: 1.5rem;
        text-align: center;
    }

    .form-divider {
        display: flex;
        align-items: center;
        gap: 15px;
        margin: 1.5rem 0;
        color: var(--text-secondary);
    }

    .form-divider::before,
    .form-divider::after {
        content: '';
        flex: 1;
        height: 1px;
        background: var(--border-color);
    }

    @media (max-width: 768px) {
        .auth-container {
            flex-direction: column;
        }
    }
</style>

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