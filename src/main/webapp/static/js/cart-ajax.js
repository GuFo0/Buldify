/**
 * Inizializza la logica AJAX per la pagina del carrello.
 * Gestisce l'aggiornamento della quantità e la rimozione degli articoli
 * in modo dinamico, senza ricaricare la pagina.
 * @param {string} contextPath Il context path dell'applicazione (es. /Buildify_v001_war).
 */
function initializeCartAjax(contextPath) {
    const cartContent = document.getElementById('cart-content');
    if (!cartContent) {
        console.error("Elemento #cart-content non trovato. L'AJAX del carrello non funzionerà.");
        return;
    }

    /**
     * Funzione centrale per inviare le richieste di aggiornamento al server.
     * @param {string} action L'azione da eseguire (es. 'update', 'remove').
     * @param {object} params I parametri da inviare (es. { carrelloItemId: 123, quantity: 2 }).
     */
    function updateCart(action, params) {
        const url = `${contextPath}/api/update-cart`;
        const body = new URLSearchParams({ action, ...params });

        fetch(url, {
            method: 'POST',
            body: body
        })
        .then(response => {
            if (!response.ok) {
                return response.json().then(err => Promise.reject(err));
            }
            return response.json();
        })
        .then(data => {
            if (data.error) {
                alert(`Errore: ${data.error}`);
            } else {
                window.location.reload();
            }
        })
        .catch(error => {
            console.error('Errore nella richiesta AJAX del carrello:', error);
            alert('Si è verificato un errore di comunicazione. Riprova.');
        });
    }

    /**
     * Listener per l'evento 'change' sugli input della quantità.
     */
    cartContent.addEventListener('change', function(event) {
        if (event.target.matches('input[type="number"].quantity-input')) {
            const input = event.target;
            const quantity = input.value;
            const params = { quantity };

            const itemId = input.dataset.itemId;
            const productId = input.dataset.productId;

            // --- LOGICA CHIAVE CON CONTROLLO SU ID=0 ---
            // Diamo priorità a itemId, ma solo se è un valore valido (diverso da "0").
            // "0" è l'ID di default per i guest e non deve essere inviato.
            if (itemId && itemId !== '0') {
                params.carrelloItemId = itemId;
            }
            // Se itemId non è valido, usiamo productId (per i guest).
            else if (productId) {
                params.productId = productId;
            }
            else {
                console.error("Nessun ID valido trovato sull'input per l'aggiornamento.");
                return;
            }

            updateCart('update', params);
        }
    });

    /**
     * Listener per l'evento 'click' per gestire i pulsanti di rimozione.
     */
    cartContent.addEventListener('click', function(event) {
        const removeButton = event.target.closest('.remove-item-btn');
        const removeBuildButton = event.target.closest('.remove-build-btn');

        // Gestione rimozione prodotto singolo
        if (removeButton) {
            event.preventDefault();
            const params = {};

            const itemId = removeButton.dataset.itemId;
            const productId = removeButton.dataset.productId;

            // --- LOGICA CHIAVE CON CONTROLLO SU ID=0 ---
            if (itemId && itemId !== '0') {
                params.carrelloItemId = itemId;
            }
            else if (productId) {
                params.productId = productId;
            }
            else {
                console.error("Nessun ID valido trovato sul pulsante di rimozione.");
                return;
            }

            if (confirm('Rimuovere questo prodotto dal carrello?')) {
                updateCart('remove', params);
            }
        }

        // Gestione rimozione build intera
        if (removeBuildButton) {
            event.preventDefault();
            const buildId = removeBuildButton.dataset.buildId;
            if (buildId && confirm('Rimuovere tutti i componenti di questa build dal carrello?')) {
                updateCart('removeBuild', { buildId });
            }
        }
    });
}