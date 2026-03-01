function findMatches() {
    const jobDesc = document.getElementById("jobDesc").value;
    const resumeInput = document.getElementById("resume");
    const resultDiv = document.getElementById("result");

    if (!jobDesc || resumeInput.files.length === 0) {
        alert("Please enter job description and upload resumes");
        return;
    }

    const formData = new FormData();
    formData.append("jobDescription", jobDesc);

    for (let i = 0; i < resumeInput.files.length; i++) {
        formData.append("resumes", resumeInput.files[i]);
    }

    fetch("http://localhost:8080/api/resume/match", {
        method: "POST",
        body: formData
    })
    .then(res => res.json())
    .then(data => {
        resultDiv.innerHTML = "<h3>Match Results</h3>";

        data.forEach(item => {
			const score = Number(item.score).toFixed(1);
			
            resultDiv.innerHTML += `
                <div class="match-card">
                    <span>${item.fileName}</span>
                    <span class="score">${item.score}%</span>
                </div>
            `;
        });
    })
    .catch(() => {
        resultDiv.innerHTML = "❌ Error connecting to server";
    });
}
