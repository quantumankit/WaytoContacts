document.addEventListener("DOMContentLoaded", function () {

    console.log("Script loaded successfully!");

    const html = document.querySelector("html");
    const changeThemeButton = document.querySelector("#theme-toggle");

    if (!changeThemeButton) {
        console.error("Theme toggle button not found!");
        return;
    }

    let currentTheme = getTheme();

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
        const span = changeThemeButton.querySelector("span");
        if (span) {
            span.textContent = theme === "dark" ? "Light" : "Dark";
        }
    }


    // Save theme in localStorage
    function setTheme(theme) {
        localStorage.setItem("theme", theme);
    }


    // Get theme from localStorage
    function getTheme() {
        return localStorage.getItem("theme") || "light";
    }

});