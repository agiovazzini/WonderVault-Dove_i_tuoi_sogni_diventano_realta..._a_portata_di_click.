/* WonderVault - Dettaglio prodotto: galleria miniature e controllo quantita */
(function () {
    "use strict";

    var mainImage = document.getElementById("detail-main-image");
    var thumbs = Array.prototype.slice.call(document.querySelectorAll(".detail-thumb"));

    thumbs.forEach(function (thumb) {
        thumb.addEventListener("click", function () {
            var nextSrc = thumb.getAttribute("data-src");
            if (!mainImage || !nextSrc) {
                return;
            }
            mainImage.src = nextSrc;
            thumbs.forEach(function (t) {
                t.classList.remove("active");
            });
            thumb.classList.add("active");
        });
    });

    var qty = document.getElementById("quantita");
    if (qty) {
        qty.addEventListener("change", function () {
            var min = parseInt(qty.getAttribute("min"), 10) || 1;
            var max = parseInt(qty.getAttribute("max"), 10) || min;
            var value = parseInt(qty.value, 10);
            if (isNaN(value) || value < min) {
                value = min;
            }
            if (value > max) {
                value = max;
            }
            qty.value = value;
        });
    }
})();
