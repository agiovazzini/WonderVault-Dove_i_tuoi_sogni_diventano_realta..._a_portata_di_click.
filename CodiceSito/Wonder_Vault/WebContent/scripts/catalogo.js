// Gestione leggera dei menu a tendina del catalogo (Franchise / Prezzo)
document.addEventListener('DOMContentLoaded', () => {
    const dropdowns = Array.from(document.querySelectorAll('.filter-dropdown'));
    if (dropdowns.length === 0) return;

    // Mantiene il menu aperto completamente visibile nell'area dello schermo
    function posizionaMenu(details) {
        const menu = details.querySelector('.filter-menu');
        if (!menu) return;

        menu.style.setProperty('--menu-shift', '0px');
        const margine = 12;
        const rect = menu.getBoundingClientRect();
        let spostamento = 0;

        if (rect.left < margine) {
            spostamento = margine - rect.left;
        } else if (rect.right > window.innerWidth - margine) {
            spostamento = (window.innerWidth - margine) - rect.right;
        }

        menu.style.setProperty('--menu-shift', spostamento + 'px');
    }

    // Quando si apre un menu, chiude gli altri e lo riposiziona se necessario
    dropdowns.forEach((details) => {
        details.addEventListener('toggle', () => {
            if (details.open) {
                dropdowns.forEach((other) => {
                    if (other !== details) other.open = false;
                });
                posizionaMenu(details);
            }
        });
    });

    // Ricalcola la posizione dei menu aperti al ridimensionamento della finestra
    window.addEventListener('resize', () => {
        dropdowns.forEach((details) => {
            if (details.open) posizionaMenu(details);
        });
    });

    // Chiude i menu aperti cliccando fuori o premendo Esc
    document.addEventListener('click', (event) => {
        dropdowns.forEach((details) => {
            if (details.open && !details.contains(event.target)) {
                details.open = false;
            }
        });
    });

    document.addEventListener('keydown', (event) => {
        if (event.key === 'Escape') {
            dropdowns.forEach((details) => { details.open = false; });
        }
    });
});
