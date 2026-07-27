(function renderPopularProducts() {
    const container = document.getElementById("popular-products");
    if (!container) return;

    const topProducts = medicines.slice(0, 6);

    container.innerHTML = topProducts
        .map(
            (product) => `
      <article class="card product-card">
        <img src="${product.image}" alt="${product.name}">
        <h3>${product.name}</h3>
        <p class="rating">⭐ ${product.rating}</p>
        <div class="price-row">
          <span class="price">₹${getDiscountedPrice(product)}</span>
          <span class="discount">${product.discount}% off</span>
        </div>
        <button class="btn btn-primary" onclick="addToCart(${product.id})">Add to Cart</button>
      </article>
    `
        )
        .join("");
})();