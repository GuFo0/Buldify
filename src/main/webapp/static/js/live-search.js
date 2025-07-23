function initializeLiveSearch(contextPath) {
    const searchBar = document.getElementById('search-bar');
    const searchOverlay = document.getElementById('search-overlay');
    const searchPopup = document.getElementById('search-results-popup');
    let debounceTimer;

     // --- AGGIUNGI QUESTO BLOCCO DI DEBUG ---
    console.log("Inizializzazione Live Search...");
    console.log("Barra di ricerca trovata:", searchBar);
    console.log("Overlay trovato:", searchOverlay);
    console.log("Popup trovato:", searchPopup);
    // --- FINE BLOCCO DI DEBUG ---

    if (!searchBar || !searchOverlay || !searchPopup) return;

    searchBar.addEventListener('input', () => {
        clearTimeout(debounceTimer);
        debounceTimer = setTimeout(() => {
            const query = searchBar.value.trim();

            if (query.length < 2) {
                hideResults();
                return;
            }

            fetch(`${contextPath}/api/product-search?q=${encodeURIComponent(query)}`)
                .then(response => response.json())
                .then(products => {
                    renderSearchResults(products, contextPath);
                });

        }, 300);
    });

    // Nasconde i risultati se l'utente clicca sull'overlay
    searchOverlay.addEventListener('click', hideResults);

    function hideResults() {
        searchOverlay.style.display = 'none';
        searchPopup.style.display = 'none';
    }

    function showResults() {
        searchOverlay.style.display = 'block';
        searchPopup.style.display = 'block';
    }

    function renderSearchResults(products, contextPath) {
        searchPopup.innerHTML = ''; // Svuota i risultati precedenti

        if (products.length === 0) {
            searchPopup.innerHTML = '<div class="search-item" style="cursor: default; justify-content: center;">Nessun risultato trovato.</div>';
        } else {
            products.forEach(product => {
                const imageUrl = `${contextPath}/static/${product.ImmaginePath || 'placeholder.png'}`;
                const productUrl = `${contextPath}/product-details?id=${product.ProdottoID}`;

                const itemHTML = `
                    <a href="${productUrl}" class="search-item">
                        <img src="${imageUrl}" alt="${product.Nome}">
                        <div class="info">
                            <span class="name">${product.Nome}</span>
                            <span class="price">€${product.Prezzo.toFixed(2)}</span>
                        </div>
                    </a>
                `;
                searchPopup.insertAdjacentHTML('beforeend', itemHTML);
            });
        }
        showResults(); // Mostra sia l'overlay che il popup
    }
}