function initializeCartAjax(contextPath) {
    const cartContent = document.getElementById('cart-content');
    if (!cartContent) return;

    // Funzione per inviare la richiesta AJAX
    function updateCart(action, params) {
        const url = `${contextPath}/api/update-cart`;
        const body = new URLSearchParams({ action, ...params });

        fetch(url, {
            method: 'POST',
            body: body
        })
        .then(response => response.json())
        .then(data => {
            if (data.error) {
                alert(data.error);
            } else {
                // Ricarica l'intera sezione del carrello con il nuovo HTML
                // Questo è più semplice che aggiornare ogni singolo campo
                window.location.reload(); // Soluzione semplice e robusta
                // Per un'esperienza più fluida, si dovrebbe implementare una funzione
                // renderCart(data) che ricostruisce l'HTML senza ricaricare la pagina.
            }
        });
    }

    // Delega degli eventi per gestire tutti i click e i cambi
    cartContent.addEventListener('change', function(event) {
        // Si attiva quando cambia il valore di un input 'number'
        if (event.target.matches('input[type="number"].quantity-input')) {
            const productId = event.target.dataset.productId;
            const quantity = event.target.value;
            updateCart('update', { productId, quantity });
        }
    });

    cartContent.addEventListener('click', function(event) {
        // Si attiva quando si clicca su un pulsante di rimozione
        const removeButton = event.target.closest('.remove-item-btn');
        if (removeButton) {
            event.preventDefault();
            const productId = removeButton.dataset.productId;
            if (confirm('Rimuovere questo prodotto dal carrello?')) {
                updateCart('remove', { productId });
            }
        }

        const removeBuildButton = event.target.closest('.remove-build-btn');
        if (removeBuildButton) {
            event.preventDefault();
            const buildId = removeBuildButton.dataset.buildId;
            if (confirm('Rimuovere tutti i componenti di questa build dal carrello?')) {
                updateCart('removeBuild', { buildId });
            }
        }
    });
}