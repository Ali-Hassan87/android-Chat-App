# Android Local Network Chat App 💬

A simple Android chat application that enables real-time messaging between an Android device and a Python local server over the same network.

This project uses socket-based communication where the Android application connects to a Python server using an IP address and port number. After a successful connection, both sides can send and receive messages instantly without requiring any external server or internet service.

---

## 📌 Features

- Real-time message transfer
- Android app to Python server communication
- Python server to Android app communication
- Connect using custom IP address
- Custom port configuration
- Works on the same WiFi / local network
- No database required
- No external backend server required
- Simple and lightweight architecture

---

## 🏗️ Working Architecture

The application follows a client-server model.


Android Application
|
| Message
↓
Python Socket Server
|
| Response
↓
Android Application


### Working Process:

1. Python server starts and listens on a specific IP address and port.
2. Android application connects to the server using the provided IP address and port.
3. Once connected, both devices can exchange messages in real time.
4. Messages sent from Android appear in the Python terminal.
5. Messages sent from the Python terminal appear inside the Android application.

---

## ⚙️ Requirements

### Android Application

- Android Studio
- Android Device / Emulator
- Same WiFi network as the server

### Python Server

- Python 3.x
- Socket library (built-in)

---

## 🚀 Setup Instructions

### Step 1: Start Python Server

Open the server folder and run:

```bash
python server.py

The server will start waiting for connections.

Step 2: Find Local IP Address

On Windows, open Command Prompt and run:

ipconfig

Find your IPv4 Address.

Example:

192.168.1.10
Step 3: Connect Android App

Enter the server details inside the app:

IP Address:
192.168.1.10

Port:
5000

After successful connection, messaging can start.

💬 Communication Example
Android → Python Server

Message sent from Android:

Hello Server

Python terminal:

Client: Hello Server
Python Server → Android

Message sent from Python:

Hello Android

Android app displays:

Server: Hello Android
🛠️ Technologies Used
Android Side
Android Studio
Java / Kotlin
Socket Programming
Server Side
Python
TCP Socket Programming
📂 Project Structure
Android-Chat-App/
│
├── Android-App/
│   ├── app/
│   └── source files
│
├── Python-Server/
│   └── server.py
│
└── README.md
