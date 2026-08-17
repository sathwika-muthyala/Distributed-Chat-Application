let stompClient = null;
let username = null;

document.getElementById('join-btn').onclick = () => {
    username = document.getElementById('name').value;
    if (username) {
        connect();
    } else {
        alert("Please enter a username");
    }
};

function connect() {
    const socket = new SockJS('/ws-chat');
    stompClient = Stomp.over(socket);

    stompClient.connect({}, frame => {
        console.log('Connected: ' + frame);

        document.getElementById('username-page').style.display = 'none';
        document.getElementById('chat-page').style.display = 'block';
        document.getElementById('user-display').innerText = 'User: ' + username;

        // Subscribe to public topic
        stompClient.subscribe('/topic/public', message => {
            showMessage(JSON.parse(message.body));
        });

        // Join the chat
        stompClient.send("/app/chat.addUser", {}, JSON.stringify({
            sender: username,
            type: 'JOIN'
        }));
    }, error => {
        console.error('Connection error: ' + error);
        alert("Could not connect to server");
    });
}

document.getElementById('send-btn').onclick = sendMessage;
document.getElementById('message').onkeypress = (e) => {
    if (e.keyCode === 13) sendMessage();
};

function sendMessage() {
    const content = document.getElementById('message').value;
    if (content && stompClient) {
        const chatMessage = {
            sender: username,
            content: content,
            type: 'CHAT'
        };
        stompClient.send("/app/chat.sendMessage", {}, JSON.stringify(chatMessage));
        document.getElementById('message').value = '';
    }
}

function showMessage(message) {
    const messageArea = document.getElementById('message-area');
    const messageElement = document.createElement('div');
    messageElement.classList.add('message', message.type);

    if (message.type === 'JOIN') {
        messageElement.innerHTML = `<div>${message.content}</div>`;
    } else {
        messageElement.innerHTML = `<span class="sender">${message.user.username}: </span><span>${message.content}</span>`;
    }

    messageArea.appendChild(messageElement);
    messageArea.scrollTop = messageArea.scrollHeight;
}
