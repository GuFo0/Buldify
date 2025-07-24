function initializeConfigurator(contextPath) {
    const cpuSelect = document.getElementById('cpu');
    const moboSelect = document.getElementById('mobo');
    const caseSelect = document.getElementById('casepc');
    const allSelects = document.querySelectorAll('.component-select');
    const totalPriceElem = document.getElementById('total-price-value');

    // Funzione helper per le chiamate fetch
    async function fetchData(url) {
        const response = await fetch(url);
        if (!response.ok) {
            throw new Error(`Errore HTTP: ${response.status}`);
        }
        return await response.json();
    }

    // Funzione helper per popolare un menu a tendina
    function populateSelect(selectElement, items, defaultText, compatibilityKey) {
        selectElement.innerHTML = `<option value="">-- ${defaultText} --</option>`;
        items.forEach(item => {
            const option = document.createElement('option');
            option.value = item.prodotto.ProdottoID;
            option.textContent = item.prodotto.Nome;
            option.setAttribute('data-price', item.prodotto.Prezzo);
            if (compatibilityKey && item[compatibilityKey]) {
                option.setAttribute(`data-${compatibilityKey}`, item[compatibilityKey]);
            }
            selectElement.appendChild(option);
        });
        selectElement.disabled = false;
    }

    // Funzione per aggiornare il prezzo totale
    function updateTotalPrice() {
        let total = 0;
        allSelects.forEach(select => {
            if (select.value) {
                const selectedOption = select.options[select.selectedIndex];
                total += parseFloat(selectedOption.getAttribute('data-price')) || 0;
            }
        });
        totalPriceElem.textContent = '€' + total.toFixed(2);
    }

    // --- LA NUOVA LOGICA CENTRALE ASINCRONA ---
    async function setupCascadingSelects() {
        // 1. Gestione CPU -> Scheda Madre
        const selectedCpuOption = cpuSelect.options[cpuSelect.selectedIndex];
        const socket = selectedCpuOption.getAttribute('data-socket');

        moboSelect.disabled = true;
        caseSelect.disabled = true;

        if (socket) {
            const motherboards = await fetchData(`${contextPath}/api/compatible-mobos?socket=${socket}`);
            populateSelect(moboSelect, motherboards, 'Seleziona una Scheda Madre', 'formato');

            // Preseleziona la scheda madre se esiste un ID salvato
            const moboIdToSelect = moboSelect.getAttribute('data-selected-id');
            if (moboIdToSelect) {
                moboSelect.value = moboIdToSelect;
            }
        }

        // 2. Gestione Scheda Madre -> Case
        const selectedMoboOption = moboSelect.options[moboSelect.selectedIndex];
        const formato = selectedMoboOption ? selectedMoboOption.getAttribute('data-formato') : null;

        if (formato) {
            const cases = await fetchData(`${contextPath}/api/compatible-cases?formato=${formato}`);
            populateSelect(caseSelect, cases, 'Seleziona un Case', null);

            // Preseleziona il case se esiste un ID salvato
            const caseIdToSelect = caseSelect.getAttribute('data-selected-id');
            if (caseIdToSelect) {
                caseSelect.value = caseIdToSelect;
            }
        }

        // 3. Aggiorna il prezzo finale
        updateTotalPrice();
    }

    // --- GESTIONE DEGLI EVENTI ---
    cpuSelect.addEventListener('change', () => {
        // Quando la CPU cambia, resetta gli ID preselezionati per i figli
        moboSelect.removeAttribute('data-selected-id');
        caseSelect.removeAttribute('data-selected-id');
        setupCascadingSelects();
    });

    moboSelect.addEventListener('change', () => {
        // Quando la mobo cambia, resetta l'ID del case
        caseSelect.removeAttribute('data-selected-id');
        setupCascadingSelects();
    });

    // Aggiungi un listener a tutti i menu per aggiornare solo il prezzo
    allSelects.forEach(select => {
        select.addEventListener('change', updateTotalPrice);
    });

    // --- AVVIO INIZIALE ---
    // Avvia la cascata al caricamento della pagina se una CPU è già selezionata (modalità modifica)
    if (cpuSelect.value) {
        setupCascadingSelects();
    }
}