/* =====================================================================
   ShopZon.in — client-side cart (localStorage, no backend/database)
   ===================================================================== */
(function () {
    "use strict";

    var STORAGE_KEY = "shopzon_cart";

    /* ---------- storage helpers ---------- */
    function loadCart() {
        try {
            return JSON.parse(localStorage.getItem(STORAGE_KEY)) || [];
        } catch (e) {
            return [];
        }
    }

    function saveCart(cart) {
        localStorage.setItem(STORAGE_KEY, JSON.stringify(cart));
    }

    function totalItems(cart) {
        return cart.reduce(function (sum, item) { return sum + item.qty; }, 0);
    }

    function subtotal(cart) {
        return cart.reduce(function (sum, item) {
            return sum + item.price * item.qty;
        }, 0);
    }

    function formatINR(n) {
        return n.toLocaleString("en-IN");
    }

    /* ---------- header cart badge ---------- */
    function refreshBadges() {
        var count = totalItems(loadCart());
        document.querySelectorAll("[data-cart-count]").forEach(function (el) {
            el.textContent = count;
        });
    }

    /* ---------- add to cart ---------- */
    function addToCart(data) {
        var cart = loadCart();
        var existing = cart.find(function (i) { return i.id === data.id; });
        if (existing) {
            existing.qty += 1;
        } else {
            cart.push({
                id: data.id,
                name: data.name,
                price: parseFloat(data.price),
                image: data.image,
                qty: 1
            });
        }
        saveCart(cart);
        refreshBadges();
        renderCartPage();
        showToast("Added to Cart");
    }

    /* ---------- toast ---------- */
    var toastEl = null;
    var toastTimer = null;
    function showToast(msg) {
        if (!toastEl) {
            toastEl = document.createElement("div");
            toastEl.className = "toast";
            document.body.appendChild(toastEl);
        }
        toastEl.textContent = msg;
        // force reflow so the transition re-triggers
        void toastEl.offsetWidth;
        toastEl.classList.add("show");
        clearTimeout(toastTimer);
        toastTimer = setTimeout(function () {
            toastEl.classList.remove("show");
        }, 1600);
    }

    /* ---------- cart page rendering ---------- */
    function changeQty(id, delta) {
        var cart = loadCart();
        var item = cart.find(function (i) { return i.id === id; });
        if (!item) { return; }
        item.qty += delta;
        if (item.qty <= 0) {
            cart = cart.filter(function (i) { return i.id !== id; });
        }
        saveCart(cart);
        refreshBadges();
        renderCartPage();
    }

    function removeItem(id) {
        var cart = loadCart().filter(function (i) { return i.id !== id; });
        saveCart(cart);
        refreshBadges();
        renderCartPage();
    }

    function renderCartPage() {
        var container = document.getElementById("cart-items");
        if (!container) { return; } // not on the cart page

        var cart = loadCart();
        var empty = document.getElementById("cart-empty");
        var subLine = document.getElementById("cart-subtotal-line");
        var summary = document.getElementById("cart-summary");

        if (cart.length === 0) {
            container.innerHTML = "";
            if (empty) { empty.style.display = "block"; }
            if (subLine) { subLine.style.display = "none"; }
            if (summary) { summary.style.display = "none"; }
            return;
        }

        if (empty) { empty.style.display = "none"; }
        if (subLine) { subLine.style.display = "block"; }
        if (summary) { summary.style.display = "block"; }

        container.innerHTML = cart.map(function (item) {
            return (
                '<div class="cart-item">' +
                    '<img src="/images/products/' + item.image + '" alt="' + item.name + '"/>' +
                    '<div>' +
                        '<a class="cart-item-name" href="/product/' + item.id + '">' + item.name + '</a>' +
                        '<div class="cart-item-stock">In stock</div>' +
                        '<div class="cart-item-controls">' +
                            '<div class="qty-box">' +
                                '<button data-dec="' + item.id + '">&minus;</button>' +
                                '<span>' + item.qty + '</span>' +
                                '<button data-inc="' + item.id + '">+</button>' +
                            '</div>' +
                            '<button class="cart-remove" data-remove="' + item.id + '">Delete</button>' +
                        '</div>' +
                    '</div>' +
                    '<div class="cart-item-price">₹' + formatINR(item.price * item.qty) + '</div>' +
                '</div>'
            );
        }).join("");

        var sub = subtotal(cart);
        var subEl = document.getElementById("cart-subtotal");
        var sumEl = document.getElementById("cart-summary-subtotal");
        if (subEl) { subEl.textContent = formatINR(sub); }
        if (sumEl) { sumEl.textContent = formatINR(sub); }
    }

    /* ---------- event wiring ---------- */
    document.addEventListener("click", function (e) {
        var addBtn = e.target.closest(".btn-add");
        if (addBtn) {
            addToCart({
                id: addBtn.getAttribute("data-id"),
                name: addBtn.getAttribute("data-name"),
                price: addBtn.getAttribute("data-price"),
                image: addBtn.getAttribute("data-image")
            });
            addBtn.classList.add("added");
            addBtn.textContent = "✓ Added";
            setTimeout(function () {
                addBtn.classList.remove("added");
                addBtn.textContent = "Add to Cart";
            }, 1200);
            return;
        }

        var inc = e.target.closest("[data-inc]");
        if (inc) { changeQty(inc.getAttribute("data-inc"), 1); return; }

        var dec = e.target.closest("[data-dec]");
        if (dec) { changeQty(dec.getAttribute("data-dec"), -1); return; }

        var rem = e.target.closest("[data-remove]");
        if (rem) { removeItem(rem.getAttribute("data-remove")); return; }
    });

    document.addEventListener("DOMContentLoaded", function () {
        refreshBadges();
        renderCartPage();
    });
})();
