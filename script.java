// Année automatique dans le footer
document.getElementById("year").textContent = new Date().getFullYear();

// Mode clair / sombre avec sauvegarde dans le navigateur
const themeToggle = document.getElementById("themeToggle");
if (localStorage.getItem("theme") === "dark") {
document.body.classList.add("dark");
themeToggle.textContent = "☀️";
}

themeToggle.addEventListener("click", () => {
document.body.classList.toggle("dark");
const isDark = document.body.classList.contains("dark");
themeToggle.textContent = isDark ? "☀️" : "🌙";
localStorage.setItem("theme", isDark ? "dark" : "light");
});

// Menu mobile
const menuBtn = document.getElementById("menuBtn");
const navLinks = document.getElementById("navLinks");
menuBtn.addEventListener("click", () => {
navLinks.classList.toggle("open");
});

// Filtrage des projets
const filterButtons = document.querySelectorAll(".filter-btn");
const cards = document.querySelectorAll(".card");

filterButtons.forEach((btn) => {
btn.addEventListener("click", () => {
filterButtons.forEach((b) => b.classList.remove("active"));
btn.classList.add("active");

const filter = btn.dataset.filter;
cards.forEach((card) => {
if (filter === "all" || card.dataset.category === filter) {
card.classList.remove("hidden");
} else {
card.classList.add("hidden");
}
});
});
});