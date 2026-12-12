const themeToggle = document.getElementById("themeToggle");

// Retrieve saved theme
const savedTheme = localStorage.getItem("smartbankTheme") || "light";

// Apply saved theme
document.documentElement.dataset.theme = savedTheme;

// Update button text
function updateThemeButton() {

    if (!themeToggle) return;

    themeToggle.textContent =
        document.documentElement.dataset.theme === "dark"
            ? "☀️ Light Mode"
            : "🌙 Dark Mode";
}

updateThemeButton();

// Handle theme switching
if (themeToggle) {

    themeToggle.addEventListener("click", function() {

        const currentTheme =
            document.documentElement.dataset.theme;

        const newTheme =
            currentTheme === "dark" ? "light" : "dark";

        document.documentElement.dataset.theme = newTheme;

        localStorage.setItem("smartbankTheme", newTheme);

        updateThemeButton();
    });
}