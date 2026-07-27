function getCart() {
    const data = localStorage.getItem(CART_KEY);
    return data ? JSON.parse(data) : [];
}

function saveCart(cart) {
    localStorage.setItem(CART_KEY, JSON.stringify(cart));
    updateCartBadge();
}

function addToCart(productId, qty = 1) {
    const cart = getCart();
    const existing = cart.find((item) => item.productId === productId);

    if (existing) {
        existing.qty += qty;
    } else {
        cart.push({ productId, qty });
    }

    saveCart(cart);
    showToast("Added to cart");
}

function removeFromCart(productId) {
    const updated = getCart().filter((item) => item.productId !== productId);
    saveCart(updated);
}

function changeQty(productId, change) {
    const cart = getCart();
    const item = cart.find((p) => p.productId === productId);
    if (!item) return;

    item.qty += change;
    if (item.qty <= 0) {
        removeFromCart(productId);
    } else {
        saveCart(cart);
    }
}

function updateCartBadge() {
    const cartCountEl = document.getElementById("cart-count");
    if (!cartCountEl) return;

    const totalQty = getCart().reduce((sum, item) => sum + item.qty, 0);
    cartCountEl.textContent = totalQty;
}

function getProductById(id) {
    return medicines.find((m) => m.id === id);
}

function getDiscountedPrice(product) {
    return Math.round(product.price * (1 - product.discount / 100));
}

function showToast(message) {
    const toast = document.getElementById("toast");
    if (!toast) return;

    toast.textContent = message;
    toast.classList.add("show");
    setTimeout(() => toast.classList.remove("show"), 1800);
}

updateCartBadge();