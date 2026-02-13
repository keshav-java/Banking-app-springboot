console.log("✅ app.js loaded");

// LOAD SOUNDS (user-trigger safe)
const depositSound = new Audio('/sounds/deposit.mp3');
const withdrawSound = new Audio('/sounds/withdraw.mp3');

document.addEventListener("DOMContentLoaded", () => {

    // =========================
    // DEPOSIT FORM
    // =========================
    const depositForm = document.getElementById("depositForm");
    if (depositForm) {
        depositForm.addEventListener("submit", function (e) {
            e.preventDefault(); // STOP instant redirect

            depositSound.currentTime = 0;
            depositSound.play().catch(() => {});

            setTimeout(() => {
                depositForm.submit(); // submit after sound
            }, 300);
        });
    }

    // =========================
    // WITHDRAW FORM
    // =========================
    const withdrawForm = document.getElementById("withdrawForm");
    if (withdrawForm) {
        withdrawForm.addEventListener("submit", function (e) {
            e.preventDefault();

            withdrawSound.currentTime = 0;
            withdrawSound.play().catch(() => {});

            setTimeout(() => {
                withdrawForm.submit();
            }, 300);
        });
    }

    // =========================
    // BALANCE COLOR ANIMATION
    // =========================
    const balanceEl = document.getElementById("balance");
    const params = new URLSearchParams(window.location.search);

    if (balanceEl) {
        if (params.get("type") === "deposit") {
            balanceEl.classList.add("green-glow");
        }
        if (params.get("type") === "withdraw") {
            balanceEl.classList.add("red-glow");
        }
    }
});