const examForm = document.getElementById("examForm");

const correctAnswersElement = document.getElementById("correctAnswers");
const wrongAnswersElement = document.getElementById("wrongAnswers");
const percentageElement = document.getElementById("percentage");
const examStatusElement = document.getElementById("examStatus");

// Answer key
const answerKey = {
    q1: "C",
    q2: "A",
    q3: "A",
    q4: "A",
    q5: "A"
};

examForm.addEventListener("submit", function(event) {

    event.preventDefault();

    let score = 0;

    const totalQuestions = Object.keys(answerKey).length;

    // Check each question
    for (let question in answerKey) {

        const selectedAnswer = document.querySelector(
            `input[name="${question}"]:checked`
        );

        if (selectedAnswer &&
            selectedAnswer.value === answerKey[question]) {

            score++;
        }
    }

    // Calculate results
    const wrongAnswers = totalQuestions - score;

    const percentage = (score / totalQuestions) * 100;

    // Display results
    correctAnswersElement.textContent =
        `Correct Answers: ${score}`;

    wrongAnswersElement.textContent =
        `Wrong Answers: ${wrongAnswers}`;

    percentageElement.textContent =
        `Percentage: ${percentage.toFixed(2)}%`;

    // Pass/Fail status (60% passing threshold)
    if (percentage >= 60) {

        examStatusElement.textContent = "Status: PASS";
        examStatusElement.style.color = "green";

    } else {

        examStatusElement.textContent = "Status: FAIL";
        examStatusElement.style.color = "red";
    }

});