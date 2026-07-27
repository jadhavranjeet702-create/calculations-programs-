const cartItemsContainer = document.getElementById("cart-items");
const summaryItems = document.getElementById("summary-items");
const summaryTotal = document.getElementById("summary-total");
const checkoutBtn = document.getElementById("checkout-btn");

function renderCart() {
    if (!cartItemsContainer) return;

    const cart = getCart();

    if (!cart.length) {
        cartItemsContainer.innerHTML = `<div class="card"><p>Your cart is empty. Add items from Medicines page.</p></div>`;
        summaryItems.textContent = "0";
        summaryTotal.textContent = "0";
        return;
    }

    let totalItems = 0;
    let totalPrice = 0;

    cartItemsContainer.innerHTML = cart
        .map((item) => {
            const product = getProductById(item.productId);
            if (!product) return "";

            const itemPrice = getDiscountedPrice(product) * item.qty;
            totalItems += item.qty;
            totalPrice += itemPrice;

            return `
        <article class="card cart-item">
          <div>
            <h3>${product.name}</h3>
            <p>${product.category}</p>
            <p><strong>₹${getDiscountedPrice(product)}</strong> x ${item.qty}</p>
          </div>
          <div>
            <div class="qty-controls">
              <button onclick="changeQty(${product.id}, -1); renderCart();">-</button>
              <span>${item.qty}</span>
              <button onclick="changeQty(${product.id}, 1); renderCart();">+</button>
            </div>
            <button class="btn btn-outline" onclick="removeFromCart(${product.id}); renderCart();">Remove</button>
          </div>
        </article>
      `;
        })
        .join("");

    summaryItems.textContent = totalItems;
    summaryTotal.textContent = totalPrice;
}

if (checkoutBtn) {
    checkoutBtn.addEventListener("click", () => {
        const cart = getCart();
        if (!cart.length) {
            showToast("Your cart is empty");
            return;
        }

        showToast("Order placed successfully (demo)");
        saveCart([]);
        renderCart();
    });
}

renderCart();