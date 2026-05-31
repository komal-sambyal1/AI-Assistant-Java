async function sendCommand() {

    const command = document.getElementById("commandInput").value;

    if(command.trim() === "") {

        alert("Please enter a command");

        return;
    }

    try {

        const response = await fetch("/execute", {

            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({//to convert javascript object to json
                command: command //open youtube
            })
        });

        const data = await response.text();

        document.getElementById("response").innerText = data;
    }

    catch(error) {

        console.error(error);

        document.getElementById("response").innerText =
            "Error connecting to server";
    }
}

function startVoice() {

    if(!('webkitSpeechRecognition' in window)) {  //to check browser supports speech recognition or not

        alert("Speech recognition not supported in this browser");

        return;
    }

    const recognition = new webkitSpeechRecognition();

    recognition.lang = "en-US";

    recognition.start();

    recognition.onstart = function() {

        document.getElementById("response").innerText =
            "Listening...";
    };

    recognition.onresult = function(event) {

        const text = event.results[0][0].transcript;//text=open youtube

        document.getElementById("commandInput").value = text;

        sendCommand();
    };

    recognition.onerror = function() {

        document.getElementById("response").innerText =
            "Voice recognition error";
    };
}