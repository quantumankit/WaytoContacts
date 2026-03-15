console.log("Script loaded successfully!");

let currentTheme = getTheme();

const html = document.querySelector("html");
const changeThemeButton = document.querySelector("#theme-toggle");

// Apply theme on page load
applyTheme(currentTheme);

// Button click event
changeThemeButton.addEventListener("click", () => {

    console.log("Theme toggle changed");

    currentTheme = currentTheme === "light" ? "dark" : "light";

    applyTheme(currentTheme);
});


// Apply theme to page
function applyTheme(theme) {

    html.classList.remove("light", "dark");
    html.classList.add(theme);

    // save theme
    setTheme(theme);

    // update button text
    changeThemeButton.querySelector("span").textContent =
        theme === "dark" ? "Light" : "Dark";
}


// Save theme in localStorage
function setTheme(theme) {
    localStorage.setItem("theme", theme);
}


// Get theme from localStorage
function getTheme() {
    return localStorage.getItem("theme") || "light";
}