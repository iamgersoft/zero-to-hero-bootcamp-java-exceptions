(function () {
  "use strict";

  const slides = Array.from(document.querySelectorAll(".slide"));
  let current = 0;
  let keyHandler = null;

  function updateUI() {
    slides.forEach((slide, i) => {
      slide.classList.toggle("active", i === current);
    });
    document.getElementById("slide-counter").textContent =
      `${current + 1} / ${slides.length}`;
    document.getElementById("progress-bar").style.width =
      `${((current + 1) / slides.length) * 100}%`;
    document.getElementById("btn-prev").disabled = current === 0;
    document.getElementById("btn-next").disabled = current === slides.length - 1;
  }

  function goTo(index) {
    if (index < 0 || index >= slides.length) return;
    current = index;
    updateUI();
  }

  function next() {
    goTo(current + 1);
  }

  function prev() {
    goTo(current - 1);
  }

  function bindKeyboard() {
    if (keyHandler) {
      document.removeEventListener("keydown", keyHandler);
    }
    keyHandler = function (e) {
      if (e.key === "ArrowRight" || e.key === " ") {
        e.preventDefault();
        next();
      } else if (e.key === "ArrowLeft") {
        e.preventDefault();
        prev();
      } else if (e.key === "Home") {
        e.preventDefault();
        goTo(0);
      } else if (e.key === "End") {
        e.preventDefault();
        goTo(slides.length - 1);
      }
    };
    document.addEventListener("keydown", keyHandler);
  }

  document.getElementById("btn-prev").addEventListener("click", prev);
  document.getElementById("btn-next").addEventListener("click", next);
  bindKeyboard();
  updateUI();
})();
