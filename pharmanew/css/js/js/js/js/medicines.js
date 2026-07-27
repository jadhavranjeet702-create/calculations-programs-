const medicineGrid = document.getElementById("medicine-grid");
const searchInput = document.getElementById("medicine-search");
const categoryFilter = document.getElementById("category-filter");

function getQueryParams() {
    const params = new URLSearchParams(window.location.search);
    return {
        search: params.get("q") || "",
        category: params.get("category") || ""
    };
}

function setupCategoryFilter() {
    const categories = [...new Set(medicines.map((m) => m.category))];
    categoryFilter.innerHTML += categories
        .map((c) => `<option value="${c}">${c}</option>`)
        .join("");
}

function renderMedicines() {
    const searchText = searchInput.value.trim().toLowerCase();
    const selectedCategory = categoryFilter.value;

    const filtered = medicines.filter((item) => {
        const matchSearch = item.name.toLowerCase().includes(searchText);
        const matchCategory = selectedCategory ? item.category === selectedCategory : true;
        return matchSearch && matchCategory;
    });

    if (!filtered.length) {
        medicineGrid.innerHTML = `<p>No medicines found. Try another search.</p>`;
        return;
    }

    medicineGrid.innerHTML = filtered
        .map(
            (product) => `
      <article class="card product-card">
        <img src="${product.image}" alt="${product.name}">
        <h3>${product.name}</h3>
        <p>${product.category}</p>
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
}

(function initMedicinesPage() {
    if (!medicineGrid) return;

    setupCategoryFilter();
    const qp = getQueryParams();

    if (qp.search) searchInput.value = qp.search;
    if (qp.category) categoryFilter.value = qp.category;

    renderMedicines();

    searchInput.addEventListener("input", renderMedicines);
    categoryFilter.addEventListener("change", renderMedicines);
})();