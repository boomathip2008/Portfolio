
// Welcome message
console.log("Welcome to Anish Portfolio!");

// Typing animation
const text = "java script developer";
let index = 0;

function typeEffect() {
    const element = document.getElementById("typing");

    if (element && index < text.length) {
        element.innerHTML += text.charAt(index);
        index++;
        setTimeout(typeEffect, 150);
    }
}

typeEffect();

// Contact form
function sendMessage() {
    alert("Thank you for contacting me! - Anish");
}
