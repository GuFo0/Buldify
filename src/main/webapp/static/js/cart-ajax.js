function initializeCartAjax(contextPath) {
    const cartContent = document.getElementById('cart-content');
    if (!cartContent) {
        return;
    }

    function updateCart(action, params) {
        const url = `${contextPath}/api/update-cart`;
        const body = new URLSearchParams({ action, ...params });

        document.body.style.cursor = 'wait';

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
            })
            .finally(() => {
                document.body.style.cursor = 'default';
            });
    }

    cartContent.addEventListener('click', function(event) {
        const quantityButton = event.target.closest('.quantity-btn');
        const removeButton = event.target.closest('.remove-item-btn');
        const removeBuildButton = event.target.closest('.remove-build-btn');

        if (quantityButton) {
            event.preventDefault();
            const controlContainer = quantityButton.closest('.quantity-control');
            const valueSpan = controlContainer.querySelector('.quantity-value');
            const currentQuantity = parseInt(valueSpan.textContent, 10);
            const change = quantityButton.dataset.action === 'increase' ? 1 : -1;
            const newQuantity = currentQuantity + change;
            const params = {};
            const itemId = controlContainer.dataset.itemId;
            const productId = controlContainer.dataset.productId;

            if (itemId && itemId !== '0') {
                params.carrelloItemId = itemId;
            } else if (productId) {
                params.productId = productId;
            } else {
                return;
            }

            if (newQuantity < 1) {
                if (confirm('Rimuovere questo prodotto dal carrello?')) {
                    updateCart('remove', params);
                }
            } else {
                params.quantity = newQuantity;
                updateCart('update', params);
            }
        }
        else if (removeButton) {
            event.preventDefault();
            const params = {};
            const itemId = removeButton.dataset.itemId;
            const productId = removeButton.dataset.productId;

            if (itemId && itemId !== '0') {
                params.carrelloItemId = itemId;
            } else if (productId) {
                params.productId = productId;
            } else {
                return;
            }

            if (confirm('Rimuovere questo prodotto dal carrello?')) {
                updateCart('remove', params);
            }
        }
        else if (removeBuildButton) {
            event.preventDefault();
            const buildId = removeBuildButton.dataset.buildId;
            if (buildId && confirm('Rimuovere tutti i componenti di questa build dal carrello?')) {
                updateCart('removeBuild', { buildId });
            }
        }
    });
}