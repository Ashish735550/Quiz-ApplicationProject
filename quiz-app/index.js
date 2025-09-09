// Login Handling
document.getElementById("loginForm").addEventListener("submit", async function(e) {
    e.preventDefault();

    let username = document.getElementById("username").value;
    let password = document.getElementById("password").value;

    try {
        let response = await fetch("http://localhost:8080/api/auth/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ username, password })
        });

        let result = await response.text();

        if (result === "login successful") {
            document.getElementById("loginMessage").innerText = "✅ Login Successful!";

            // Show Landing Page and Navbar
            document.getElementById("login-page").style.display = "none";
            document.getElementById("landing-page").style.display = "block";
            document.getElementById("quiz-header").style.display = "block";
            document.querySelector(".main-nav").style.display = "flex";
        } else {
            document.getElementById("loginMessage").innerText = "❌ Invalid Username or Password";
        }
    } catch (error) {
        document.getElementById("loginMessage").innerText = "⚠️ Error connecting to server";
    }
});

function startQuiz(quizType) {
    alert(`Starting ${quizType.charAt(0).toUpperCase() + quizType.slice(1)} Quiz!`);
    
    // Redirecting to the corresponding quiz page based on the selected type
    window.location.href = `${quizType}-quiz.html`; // Assumes pages are named quiz-java.html, quiz-python.html, etc.
}

