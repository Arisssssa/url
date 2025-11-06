document.addEventListener("DOMContentLoaded", function () {
    const elements = document.querySelectorAll(".card, .result-box, .logo");
    elements.forEach((el, i) => {
        el.style.opacity = "0";
        el.style.transform = "translateY(20px)";
        setTimeout(() => {
            el.style.transition = "all 0.8s ease";
            el.style.opacity = "1";
            el.style.transform = "translateY(0)";
        }, 100 * i);
    });
});