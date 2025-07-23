function initializeBuildsFilter(contextPath) {
    const slider = document.getElementById('price-slider');
    const priceDisplay = document.getElementById('price-display');
    const buildsGrid = document.getElementById('builds-grid');

    // Se lo slider non è presente in pagina, esci per evitare errori
    if (!slider) return;

    // 1. Inizializza lo slider con i tuoi requisiti
    noUiSlider.create(slider, {
        start: [100, 5000], // Valori iniziali min e max
        connect: true,      // La barra tra i due handle sarà colorata
        step: 50,           // Incremento di 50€
        range: {
            'min': 100,
            'max': 5000
        },
        format: { // Formattazione per visualizzare il simbolo dell'euro
            to: function (value) {
                return '€' + parseInt(value);
            },
            from: function (value) {
                return Number(value.replace('€', ''));
            }
        }
    });

    // 2. Funzione per recuperare e renderizzare le build tramite AJAX
    function fetchAndRenderBuilds(minPrice, maxPrice) {
        buildsGrid.innerHTML = '<p>Ricerca in corso...</p>';

        // Costruisce l'URL per la chiamata API
        const url = new URL(`${contextPath}/api/filter-builds`, window.location.origin);
        if (minPrice) url.searchParams.append('minPrice', minPrice);
        if (maxPrice) url.searchParams.append('maxPrice', maxPrice);

        fetch(url)
            .then(response => {
                if (!response.ok) {
                    throw new Error('Errore di rete o del server.');
                }
                return response.json();
            })
            .then(data => {
                renderBuilds(data, contextPath);
            })
            .catch(error => {
                console.error('Errore nel recuperare le build:', error);
                buildsGrid.innerHTML = '<p>Si è verificato un errore nel caricamento delle build.</p>';
            });
    }

    // 3. Funzione per generare l'HTML delle build e inserirlo nella pagina
    function renderBuilds(data, contextPath) {
        buildsGrid.innerHTML = ''; // Svuota la griglia

        if (!data.builds || data.builds.length === 0) {
            buildsGrid.innerHTML = '<p>Nessuna build trovata con i filtri selezionati.</p>';
            return;
        }

        // Il set di ID delle build private dell'utente, ricevuto dall'API
        const privateBuildIds = new Set(data.privateBuildIds || []);

        data.builds.forEach(build => {
            const caseProduct = data.caseImagePaths[build.buildID];
            const imageUrl = caseProduct ? `${contextPath}/static/${caseProduct}` : `${contextPath}/static/images/placeholder.png`;

            let priceHTML = '';
            const discountedPrice = build.discountedPrice;
            const totalPrice = build.totalPrice;

            if (discountedPrice != null && discountedPrice < totalPrice) {
                priceHTML = `
                    <span style="text-decoration: line-through; color: #6c757d; font-size: 0.8em;">
                        €${totalPrice.toFixed(2)}
                    </span>
                    <br>
                    €${discountedPrice.toFixed(2)}
                `;
            } else {
                priceHTML = `€${totalPrice.toFixed(2)}`;
            }

            // --- NUOVA LOGICA: Aggiungiamo l'etichetta se l'ID della build è nel set ---
            let privateLabelHTML = '';
            if (privateBuildIds.has(build.buildID)) {
                privateLabelHTML = `
                    <div style="position: absolute; top: 10px; right: -5px; background-color: #007bff; color: white; padding: 5px 10px; font-size: 0.8em; border-radius: 3px; z-index: 1;">
                        La Mia Build
                    </div>
                `;
            }

            const buildCardHTML = `
                <div class="product-card" style="position: relative;">
                    ${privateLabelHTML}
                    <img src="${imageUrl}" alt="${build.nome}">
                    <h3>${build.nome}</h3>
                    <p class="price">${priceHTML}</p>
                    <a href="${contextPath}/build/details?id=${build.buildID}" class="button">Visualizza Dettagli</a>
                </div>
            `;
            buildsGrid.insertAdjacentHTML('beforeend', buildCardHTML);
        });
    }

    // 4. Collega gli eventi dello slider
    slider.noUiSlider.on('update', function (values, handle) {
        // Aggiorna il display del prezzo mentre l'utente muove lo slider
        priceDisplay.innerHTML = `Intervallo di prezzo: <strong>${values[0]} - ${values[1]}</strong>`;
    });

    slider.noUiSlider.on('change', function (values, handle) {
        // Quando l'utente rilascia lo slider, fai la chiamata AJAX
        const minPrice = slider.noUiSlider.get(true)[0];
        const maxPrice = slider.noUiSlider.get(true)[1];
        fetchAndRenderBuilds(minPrice, maxPrice);
    });

    // 5. Caricamento iniziale di tutte le build (senza filtri di prezzo)
    fetchAndRenderBuilds(100, 5000);
}