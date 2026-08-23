function openTab(tabName, element) {

    // remove active class from all tabs
    let tabs = document.querySelectorAll(".tab");
    tabs.forEach(tab => tab.classList.remove("active"));

    // activate clicked tab
    element.classList.add("active");

    // collapse top bar to left (MS Suite feel)
    document.getElementById("topBar").classList.add("collapsed");

    // show chat container
    document.getElementById("chatContainer").style.display = "flex";

    // optional: change context based on tab
    console.log("Opened:", tabName);
}

function sendMessage() {
    let input = document.getElementById("userInput");
    let text = input.value;

    if (!text) return;

    let chatBox = document.getElementById("chatBox");

    // user message
    let userMsg = document.createElement("div");
    userMsg.className = "message user";
    userMsg.innerText = text;
    chatBox.appendChild(userMsg);

    input.value = "";

    // bot reply (mock)
    setTimeout(() => {
        let botMsg = document.createElement("div");
        botMsg.className = "message bot";
        botMsg.innerText = "This is a simulated response for: " + text;
        chatBox.appendChild(botMsg);

        chatBox.scrollTop = chatBox.scrollHeight;
    }, 600);
}
function switchTab(tabId, element) {

    // hide all tabs
    document.querySelectorAll('.chat-container').forEach(tab => {
        tab.style.display = "none";
    });

    // show selected tab
    document.getElementById(tabId).style.display = "block";

    // active tab UI
    document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
    element.classList.add('active');
}