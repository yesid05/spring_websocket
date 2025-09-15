const webSocket = new WebSocket('ws://localhost:8080/websocket')

const txtName = document.querySelector('#txtName');
const lblName = document.querySelector('#lblName');
const lblList = document.querySelector('#lblList');
const btnGreet = document.querySelector('#btnGreet');
const btnDisconnect = document.querySelector('#btnDisconnect');

webSocket.addEventListener('open', (event) => {
    alert('Open connection');
});

webSocket.addEventListener('message',(event) => {
    
    lblName.textContent = event.data;
});

btnGreet.addEventListener('click', function (event) {
    webSocket.send(txtName.value);
});

btnDisconnect.addEventListener('click', (event) => {
    if(webSocket != null){
        webSocket.close();
    }
});
