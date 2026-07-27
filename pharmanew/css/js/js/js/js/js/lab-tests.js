(function renderLabTests() {
    const grid = document.getElementById("lab-tests-grid");
    if (!grid) return;

    grid.innerHTML = labTests
        .map(
            (test) => `
      <article class="card">
        <h3>${test.name}</h3>
        <p>Starting at <strong>₹${test.price}</strong></p>
        <p>Report Time: ${test.reportTime}</p>
        <button class="btn btn-primary" onclick="showToast('Lab test booked (demo)')">Book Now</button>
      </article>
    `
        )
        .join("");
})();