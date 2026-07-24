const yearElement = document.getElementById("current-year");

if (yearElement) {
    yearElement.textContent = `Bogotá D.C. · ${new Date().getFullYear()}`;
}
