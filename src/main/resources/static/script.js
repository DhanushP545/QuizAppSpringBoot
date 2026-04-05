let questions = [];
let responses = [];

// Load questions from backend
async function loadQuestions() {
    const res = await fetch("http://localhost:8080/quiz");
    questions = await res.json();

    displayQuestions();
}

// Render questions to UI
function displayQuestions() {
    const quizDiv = document.getElementById("quiz");
    quizDiv.innerHTML = "";

    questions.forEach((q, index) => {
        const div = document.createElement("div");

        div.innerHTML = `
            <h3>${index + 1}. ${q.questionTitle}</h3>

            <label>
                <input type="radio" name="q${q.id}" value="${q.optionA}">
                ${q.optionA}
            </label><br>

            <label>
                <input type="radio" name="q${q.id}" value="${q.optionB}">
                ${q.optionB}
            </label><br>

            <label>
                <input type="radio" name="q${q.id}" value="${q.optionC}">
                ${q.optionC}
            </label><br>

            <label>
                <input type="radio" name="q${q.id}" value="${q.optionD}">
                ${q.optionD}
            </label><br><br>
        `;

        quizDiv.appendChild(div);
    });
}

// Collect answers
function collectResponses() {
    responses = [];

    questions.forEach(q => {
        const selected = document.querySelector(`input[name="q${q.id}"]:checked`);

        if (selected) {
            responses.push({
                id: q.id,
                response: selected.value
            });
        }
    });
}

// Submit quiz
async function submitQuiz() {
    collectResponses();

    const res = await fetch("http://localhost:8080/submit", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(responses)
    });

    const score = await res.text();

    document.getElementById("score").innerText = "Your score: " +score;
}

loadQuestions();