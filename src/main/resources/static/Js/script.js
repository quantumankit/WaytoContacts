console.log("Script loaded successfully!");


let currrentTheme = getTheme();
// intially set theme on page load
changeTheme();


// TODO:
function changeTheme() {
    // set to web page
    document.querySelector('html').classList.add(currrentTheme);

    // set the listener to toggle button
    const document.querySelector('#theme-toggle')
}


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