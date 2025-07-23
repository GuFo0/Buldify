function initializeConfigurator(contextPath) {
    const cpuSelect = document.getElementById('cpu');
    const moboSelect = document.getElementById('mobo');
    const caseSelect = document.getElementById('casepc');
    const allSelects = document.querySelectorAll('.component-select');
    const totalPriceElem = document.getElementById('total-price-value');

    // Funzione per aggiornare il prezzo totale
    function updateTotalPrice() {
        let total = 0;
        allSelects.forEach(select => {
            if (select.value) {
                let spanPriceElement = document.getElementById(`price-${select.id}`);
                const selectedOption = select.options[select.selectedIndex];
                spanPriceElement.textContent = '€' + selectedOption.getAttribute('data-price');
                total += parseFloat(selectedOption.getAttribute('data-price')) || 0;
            }
        });
        totalPriceElem.textContent = '€' + total.toFixed(2);
    }

    // Funzione per popolare un menu a tendina con i dati da AJAX
    function populateSelect(selectElement, items, defaultText, compatibilityKey) {
        selectElement.innerHTML = `<option value="">-- ${defaultText} --</option>`; // Reset

        if (!items || items.length === 0) {
            selectElement.disabled = true;
            return;
        }

        // --- DEBUG DETTAGLIATO ---
        console.log("Inizio a popolare il menu. Primo item ricevuto:", items[0]);

        items.forEach(item => {
            const option = document.createElement('option');
            option.value = item.ProdottoID;
            option.textContent = item.Nome;
            option.setAttribute('data-price', item.Prezzo);
            // Aggiunge l'attributo di compatibilità per il passaggio successivo
            if (compatibilityKey && item[compatibilityKey]) {
                option.setAttribute(`data-${compatibilityKey}`, item[compatibilityKey]);
            }
            selectElement.appendChild(option);
        });
        selectElement.disabled = false;
    }

    // 1. Evento: l'utente seleziona una CPU
    cpuSelect.addEventListener('change', function() {
        const selectedOption = this.options[this.selectedIndex];
        const socket = selectedOption.getAttribute('data-socket');

        console.log("Socket selezionato:", socket);

        moboSelect.innerHTML = '<option value="">-- Caricamento... --</option>';
        moboSelect.disabled = true;
        caseSelect.innerHTML = '<option value="">-- Prima seleziona una Scheda Madre --</option>';
        caseSelect.disabled = true;
        updateTotalPrice();

        if (socket) {
            // Usa il contextPath passato come argomento per costruire l'URL corretto
            fetch(`${contextPath}/api/compatible-mobos?socket=${socket}`)
                .then(response => response.json())
                .then(motherboards => {
                      console.log("Dati ricevuti dal server:", motherboards);
                    populateSelect(moboSelect, motherboards, 'Seleziona una Scheda Madre', 'formato');
                });
        }
    });

    // 2. Evento: l'utente seleziona una Scheda Madre
    moboSelect.addEventListener('change', function() {
        const selectedOption = this.options[this.selectedIndex];
        const formato = selectedOption.getAttribute('data-formato');

        caseSelect.innerHTML = '<option value="">-- Caricamento... --</option>';
        caseSelect.disabled = true;
        updateTotalPrice();

        if (formato) {
            // Usa il contextPath passato come argomento
            fetch(`${contextPath}/api/compatible-cases?formato=${formato}`)
                .then(response => response.json())
                .then(cases => {
                    populateSelect(caseSelect, cases, 'Seleziona un Case', null);
                });
        }
    });

    // Aggiungi un listener a tutti i menu per aggiornare il prezzo
    allSelects.forEach(select => {
        select.addEventListener('change', updateTotalPrice);
    });
}
