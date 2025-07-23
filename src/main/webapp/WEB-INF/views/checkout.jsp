<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="header.jspf" %>

<style>
    .checkout-container {
        max-width: 1200px;
        margin: 2rem auto;
        padding: 0 20px;
    }

    .checkout-header {
        text-align: center;
        margin-bottom: 2rem;
    }

    .checkout-title {
        font-size: 2.5rem;
        background: linear-gradient(to right, var(--violet-400), var(--violet-200));
        -webkit-background-clip: text;
        background-clip: text;
        color: transparent;
        font-weight: 800;
        margin-bottom: 1rem;
    }

    .checkout-content {
        display: flex;
        gap: 30px;
        background: var(--bg-card);
        border-radius: 16px;
        border: 1px solid var(--border-color);
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.3);
        overflow: hidden;
    }

    .shipping-form {
        flex: 1.5;
        padding: 30px;
        border-right: 1px solid var(--border-color);
    }

    .order-summary {
        flex: 1;
        padding: 30px;
        background: linear-gradient(to bottom, var(--violet-900), var(--violet-800));
        color: white;
    }

    .section-title {
        font-size: 1.8rem;
        color: var(--violet-300);
        margin-bottom: 1.5rem;
        padding-bottom: 10px;
        border-bottom: 2px solid var(--violet-700);
    }

    .order-summary .section-title {
        color: var(--violet-200);
        border-bottom: 2px solid var(--violet-500);
    }

    .form-row {
        display: flex;
        gap: 20px;
        margin-bottom: 25px;
    }

    .form-group {
        flex: 1;
    }

    .form-group label {
        display: block;
        margin-bottom: 10px;
        font-weight: 500;
        color: var(--text-secondary);
    }

    .form-group input {
        width: 100%;
        padding: 14px 18px;
        border-radius: 10px;
        border: 1px solid var(--border-color);
        background: var(--bg-secondary);
        color: var(--text-primary);
        font-size: 1.1rem;
        transition: all 0.3s;
    }

    .form-group input:focus {
        border-color: var(--violet-500);
        box-shadow: 0 0 0 3px rgba(138, 43, 226, 0.2);
        outline: none;
    }

    .payment-method {
        background: var(--bg-secondary);
        border-radius: 12px;
        padding: 20px;
        border: 1px solid var(--violet-500);
        margin: 30px 0;
        text-align: center;
    }

    .payment-method p {
        font-size: 1.2rem;
        color: var(--violet-300);
        font-weight: 600;
        margin: 0;
    }

    .complete-order-btn {
        width: 100%;
        padding: 16px;
        background: var(--violet-600);
        color: white;
        border: none;
        border-radius: 10px;
        font-weight: 600;
        font-size: 1.1rem;
        cursor: pointer;
        transition: all 0.3s;
        box-shadow: 0 4px 12px rgba(138, 43, 226, 0.3);
    }

    .complete-order-btn:hover {
        background: var(--violet-500);
        transform: translateY(-3px);
        box-shadow: 0 6px 18px rgba(138, 43, 226, 0.4);
    }

    .summary-item {
        display: flex;
        justify-content: space-between;
        padding: 15px 0;
        border-bottom: 1px solid rgba(255, 255, 255, 0.1);
    }

    .summary-label {
        color: var(--violet-200);
    }

    .summary-value {
        font-weight: 600;
        color: white;
    }

    .discount-value {
        color: #a0ffa0;
    }

    .total-row {
        display: flex;
        justify-content: space-between;
        padding: 20px 0;
        margin-top: 15px;
        border-top: 2px solid var(--violet-500);
        font-size: 1.4rem;
    }

    .total-label {
        color: white;
        font-weight: 700;
    }

    .total-value {
        color: var(--violet-200);
        font-weight: 800;
    }

    @media (max-width: 992px) {
        .checkout-content {
            flex-direction: column;
        }

        .shipping-form {
            border-right: none;
            border-bottom: 1px solid var(--border-color);
        }

        .form-row {
            flex-direction: column;
            gap: 15px;
        }
    }
</style>

<div class="checkout-container">
    <div class="checkout-header">
        <h1 class="checkout-title">Checkout</h1>
        <p class="checkout-description">Completa il tuo ordine inserendo i dati di spedizione</p>
    </div>

    <div class="checkout-content">
        <div class="shipping-form">
            <h2 class="section-title">Dettagli di Spedizione</h2>

            <form action="${pageContext.request.contextPath}/checkout" method="post">
                <div class="form-row">
                    <div class="form-group">
                        <label for="indirizzo">Indirizzo</label>
                        <input type="text" id="indirizzo" name="indirizzo" value="${sessionScope.user.indirizzo}" required>
                    </div>

                    <div class="form-group">
                        <label for="cap">Codice Postale (CAP)</label>
                        <input type="text" id="cap" name="cap" value="${sessionScope.user.cap}" required pattern="[0-9]{5}">
                    </div>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label for="citta">Città</label>
                        <input type="text" id="citta" name="citta" value="${sessionScope.user.citta}" required>
                    </div>

                    <div class="form-group">
                        <label for="provincia">Provincia</label>
                        <input type="text" id="provincia" name="provincia" value="${sessionScope.user.provincia}" required>
                    </div>
                </div>

                <div class="payment-method">
                    <p>Metodo di Pagamento: Carta di Credito (simulato)</p>
                </div>

                <button type="submit" class="complete-order-btn">Completa Ordine</button>
            </form>
        </div>

        <div class="order-summary">
            <h2 class="section-title">Riepilogo Ordine</h2>

            <div class="summary-item">
                <span class="summary-label">Subtotale</span>
                <span class="summary-value">
                    <fmt:formatNumber value="${cartData.subtotal}" type="currency" currencySymbol="€" />
                </span>
            </div>

            <div class="summary-item">
                <span class="summary-label">Sconti</span>
                <span class="summary-value discount-value">
                    - <fmt:formatNumber value="${cartData.totalDiscount}" type="currency" currencySymbol="€" />
                </span>
            </div>

            <div class="total-row">
                <span class="total-label">Totale</span>
                <span class="total-value">
                    <fmt:formatNumber value="${cartData.total}" type="currency" currencySymbol="€" />
                </span>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>