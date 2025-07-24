/**
 * Inizializza la logica AJAX per la pagina del configuratore di build.
 * Gestisce la compatibilità a cascata (CPU -> Scheda Madre -> Case) e
 * la preselezione dei componenti in modalità di modifica.
 *
 * @param {string} contextPath Il context path dell'applicazione.
 * @param {object | null} editData Un oggetto contenente gli ID dei componenti
 *                                 da preselezionare in modalità modifica, o null se in modalità creazione.
 */
function initializeConfigurator(contextPath, editData) {
    // Riferimenti agli elementi del DOM
    const cpuSelect = document.getElementById('cpu');
    const moboSelect = document.getElementById('mobo');
    const caseSelect = document.getElementById('casepc');
    const allSelects = document.querySelectorAll('.component-select');
    const totalPriceElem = document.getElementById('total-price-value');

    /**
     * Funzione helper per eseguire chiamate fetch e gestire la risposta JSON.
     * @param {string} url L'URL dell'API da chiamare.
     * @returns {Promise<any>} Una promessa che si risolve con i dati JSON.
     */
    async function fetchData(url) {
        const response = await fetch(url);
        if (!response.ok) {
            throw new Error(`Errore di rete: ${response.status} ${response.statusText}`);
        }
        return await response.json();
    }

    /**
     * Popola un elemento <select> con le opzioni fornite.
     * @param {HTMLSelectElement} selectElement L'elemento <select> da popolare.
     * @param {Array<object>} items Un array di oggetti (DTO) da usare per le opzioni.
     * @param {string} defaultText Il testo per l'opzione di default (es. "Seleziona...").
     * @param {string | null} compatibilityKey La chiave per l'attributo data-* di compatibilità (es. 'formato').
     */
    function populateSelect(selectElement, items, defaultText, compatibilityKey) {
        selectElement.innerHTML = `<option value="">-- ${defaultText} --</option>`;

        if (!items || !Array.isArray(items)) {
            console.error("Dati non validi ricevuti per popolare il menu:", items);
            selectElement.disabled = true;
            return;
        }

        items.forEach(item => {
            try {
                if (!item.prodotto) {
                    console.error("Item malformato, manca la proprietà 'prodotto':", item);
                    return; // Salta questo item se non ha la struttura attesa
                }
                const option = document.createElement('option');
                option.value = item.prodotto.prodottoID;
                option.textContent = item.prodotto.nome;
                option.setAttribute('data-price', item.prodotto.prezzo);

                if (compatibilityKey && item[compatibilityKey]) {
                    option.setAttribute(`data-${compatibilityKey}`, item[compatibilityKey]);
                }
                selectElement.appendChild(option);
            } catch (e) {
                console.error("Errore durante la creazione di un'opzione:", e, "Item problematico:", item);
            }
        });

        selectElement.disabled = items.length === 0;
    }

    /**
     * Calcola e aggiorna il prezzo totale della build visualizzato.
     */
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

    /**
     * Gestisce la logica a cascata per le schede madri, basata sulla CPU selezionata.
     */
    async function setupMotherboardSelect() {
        const selectedCpuOption = cpuSelect.options[cpuSelect.selectedIndex];
        const socket = selectedCpuOption ? selectedCpuOption.getAttribute('data-socket') : null;

        // Disabilita e resetta sempre i menu dipendenti
        moboSelect.innerHTML = '<option value="">-- Prima seleziona una CPU --</option>';
        moboSelect.disabled = true;
        caseSelect.innerHTML = '<option value="">-- Prima seleziona una Scheda Madre --</option>';
        caseSelect.disabled = true;

        if (socket) {
            try {
                moboSelect.innerHTML = '<option value="">-- Caricamento... --</option>';
                const motherboards = await fetchData(`${contextPath}/api/compatible-mobos?socket=${socket}`);
                populateSelect(moboSelect, motherboards, 'Seleziona una Scheda Madre', 'formato');

                // Se siamo in modalità modifica, prova a preselezionare la scheda madre
                if (editData && editData.mobo) {
                    moboSelect.value = editData.mobo;
                }

                // Se una scheda madre è stata selezionata (manualmente o in automatico),
                // attiva la cascata successiva per i case.
                if (moboSelect.value) {
                    await setupCaseSelect();
                }
            } catch (error) {
                console.error("Impossibile caricare le schede madri:", error);
                moboSelect.innerHTML = '<option value="">-- Errore di caricamento --</option>';
            }
        }
        updateTotalPrice();
    }

    /**
     * Gestisce la logica a cascata per i case, basata sulla scheda madre selezionata.
     */
    async function setupCaseSelect() {
        const selectedMoboOption = moboSelect.options[moboSelect.selectedIndex];
        const formato = selectedMoboOption ? selectedMoboOption.getAttribute('data-formato') : null;

        caseSelect.innerHTML = '<option value="">-- Prima seleziona una Scheda Madre --</option>';
        caseSelect.disabled = true;

        if (formato) {
            try {
                caseSelect.innerHTML = '<option value="">-- Caricamento... --</option>';
                const cases = await fetchData(`${contextPath}/api/compatible-cases?formato=${formato}`);
                populateSelect(caseSelect, cases, 'Seleziona un Case', null);

                // Se siamo in modalità modifica, prova a preselezionare il case
                if (editData && editData.casepc) {
                    caseSelect.value = editData.casepc;
                }
            } catch (error) {
                console.error("Impossibile caricare i case:", error);
                caseSelect.innerHTML = '<option value="">-- Errore di caricamento --</option>';
            }
        }
        updateTotalPrice();
    }

    // --- GESTIONE DEGLI EVENTI ---
    cpuSelect.addEventListener('change', () => {
        // Quando la CPU cambia, resetta i dati di modifica per i figli per evitare selezioni errate
        if (editData) {
            editData.mobo = null;
            editData.casepc = null;
        }
        setupMotherboardSelect();
    });

    moboSelect.addEventListener('change', () => {
        if (editData) {
            editData.casepc = null;
        }
        setupCaseSelect();
    });

    // Aggiorna il prezzo totale ogni volta che un qualsiasi componente cambia
    allSelects.forEach(select => {
        select.addEventListener('change', updateTotalPrice);
    });

    // --- AVVIO INIZIALE ---
    if (cpuSelect.value) {
        // Se una CPU è già selezionata (modalità modifica), avvia la cascata
        setupMotherboardSelect();
    } else {
        // Altrimenti (modalità creazione), calcola solo il prezzo iniziale (che sarà 0)
        updateTotalPrice();
    }
}