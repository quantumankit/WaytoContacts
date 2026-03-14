console.log("Script loaded successfully!");

// Theme toggle functionality
const themeToggleBtn = document.getElementById('theme-toggle');
const htmlElement = document.documentElement;

let currrentTheme = "light";


// TODO:
function changeTheme() { }


//SEt theme to local storage
function setTheme(theme) {
    localStorage.setItem('theme', theme);
}

// Get theme from local storage
function getTheme() {
    let theme = localStorage.getItem("theme");
    if (theme)
        return theme;
    else
        return "light";
}