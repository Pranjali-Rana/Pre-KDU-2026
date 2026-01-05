let defaultMinutes = 25;
let timeLeft = defaultMinutes * 60;
let timer = null;
let sessionsCompleted = 0;

const timeDisplay = document.getElementById("time");
const sessionsDisplay = document.getElementById("sessions");
const minutesInput = document.getElementById("minutesInput");

document.getElementById("startBtn").addEventListener("click", startTimer);
document.getElementById("pauseBtn").addEventListener("click", pauseTimer);
document.getElementById("resetBtn").addEventListener("click", resetTimer);
document.getElementById("setBtn").addEventListener("click", setCustomTimer);

function updateDisplay() {
  const minutes = Math.floor(timeLeft / 60);
  const seconds = timeLeft % 60;
  timeDisplay.textContent =
    String(minutes).padStart(2, "0") + ":" +
    String(seconds).padStart(2, "0");
}

function startTimer() {
  if (timer !== null) return;

  timer = setInterval(() => {
    if (timeLeft > 0) {
      timeLeft--;
      updateDisplay();
    } else {
      clearInterval(timer);
      timer = null;
      sessionsCompleted++;
      sessionsDisplay.textContent = sessionsCompleted;
      alert("Session Complete!");
      timeLeft = defaultMinutes * 60;
      updateDisplay();
    }
  }, 1000);
}

function pauseTimer() {
  clearInterval(timer);
  timer = null;
}

function resetTimer() {
  clearInterval(timer);
  timer = null;
  timeLeft = defaultMinutes * 60;
  updateDisplay();
}

function setCustomTimer() {
  const minutes = Number(minutesInput.value);

  if (minutes < 1 || minutes > 60 || isNaN(minutes)) {
    alert("Please enter a number between 1 and 60");
    return;
  }

  defaultMinutes = minutes;
  timeLeft = minutes * 60;
  updateDisplay();
  pauseTimer();
}

updateDisplay();

