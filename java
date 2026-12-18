const revealItems = document.querySelectorAll("[data-reveal]");

const observer = new IntersectionObserver((entries) => {
  entries.forEach((entry) => {
    if (entry.isIntersecting) {
      entry.target.classList.add("visible");
      observer.unobserve(entry.target);
    }
  });
}, { threshold: 0.15 });

revealItems.forEach((item) => observer.observe(item));

const heartButton = document.querySelector("#heartButton");

heartButton.addEventListener("click", (event) => {
  const rect = event.currentTarget.getBoundingClientRect();

  for (let i = 0; i < 14; i += 1) {
    const heart = document.createElement("span");
    heart.className = "heart";
    heart.textContent = i % 3 === 0 ? "♡" : "♥";
    heart.style.left = `${rect.left + rect.width / 2 + (Math.random() - 0.5) * 150}px`;
    heart.style.top = `${rect.top + rect.height / 2}px`;
    heart.style.animationDelay = `${Math.random() * 0.25}s`;
    heart.style.fontSize = `${16 + Math.random() * 18}px`;
    document.body.appendChild(heart);
    heart.addEventListener("animationend", () => heart.remove());
  }
});
