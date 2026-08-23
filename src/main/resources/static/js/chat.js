
let activeTab = "email";

function switchTab(tab) {
    activeTab = tab;

    document.querySelectorAll(".tab").forEach(btn => btn.classList.remove("active"));

    if (tab === "email") document.querySelectorAll(".tab")[0].classList.add("active");
    if (tab === "code") document.querySelectorAll(".tab")[1].classList.add("active");
    if (tab === "nik") document.querySelectorAll(".tab")[2].classList.add("active");

    document.getElementById("chatBox").innerHTML +=
        `<div style="color: gray;">Switched to ${tab.toUpperCase()} GPT</div>`;
}

function sendMessage() {
    let input = document.getElementById("input");
    let msg = input.value;

    let chatBox = document.getElementById("chatBox");

    chatBox.innerHTML += `<div><b>You:</b> ${msg}</div>`;

    let url = "";

    if (activeTab === "email") url = "/api/email-assistant";
    if (activeTab === "code") url = "/api/code-assistant";
    if (activeTab === "nik") url = "/api/nik-gpt";
fetch(url, {
    method: "POST",
    headers: {
        "Content-Type": "application/json"
    },
    body: JSON.stringify({
        msg: msg
    })
})
.then(res => res.text())
.then(data => {
    chatBox.innerHTML += `<div><b>Bot:</b> ${data}</div>`;
});

input.value = "";
}