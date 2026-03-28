# 💬 Real-Time Chat Application

## 🚀 Project Overview

This is a **real-time chat application** built using Java that allows multiple users to communicate simultaneously using **socket programming and multithreading**.

It supports authentication, chat rooms, and emoji-based messaging — making it a strong **intermediate-level networking project**.

---

## 🔥 Features

* 🔐 User Registration & Login (Username + Password)
* 💬 Real-time Messaging (Multithreading)
* 📡 Client-Server Architecture (Socket Programming)
* 🧾 Chat Rooms / Group Chat Support
* 🟢 Online User Broadcast
* ❤️ Emoji Support (text → emoji conversion)
* ⚡ Multiple Clients at the same time

---

## 🧠 Concepts Used

* Java Socket Programming
* Multithreading
* OOP (Object-Oriented Programming)
* Collections (HashMap, HashSet)
* Input/Output Streams

---

## 📁 Project Structure

```
chat-app/
│
├── ChatServer.java   # Server-side logic
└── ChatClient.java   # Client-side application
```

---

## ⚙️ How It Works

### 🖥️ Server

* Listens on port `5000`
* Accepts multiple client connections
* Handles each client using a **separate thread**
* Manages users, authentication, and chat rooms

### 💻 Client

* Connects to server
* Sends messages
* Receives messages in real-time using a background thread

---

## ▶️ How to Run

### 1️⃣ Compile Files

```bash
javac ChatServer.java
javac ChatClient.java
```

### 2️⃣ Start Server

```bash
java ChatServer
```

### 3️⃣ Start Client (open multiple terminals)

```bash
java ChatClient
```

---

## 🔐 Login System

* New users are automatically **registered**
* Existing users must enter the correct password
* Wrong password → connection terminated ❌

---

## 💬 Usage

### Normal Chat

```
Hello everyone :)
```

### Chat Room

```
/room room1 Hello team 🔥
```

---

## ❤️ Emoji Support

| Text   | Emoji |
| ------ | ----- |
| :)     | 😊    |
| :(     | 😢    |
| <3     | ❤️    |
| :fire: | 🔥    |
| :lol:  | 😂    |

---

## 📌 Example Output

```
🟢 yogesh joined the chat
💬 yogesh: Hello everyone 😊
👥 [room1] yogesh: Hello devs 🔥
```

---

## 🚀 Future Improvements

* 🌐 GUI (JavaFX / Swing)
* 🔒 Encrypted communication
* 📱 Mobile app integration
* ☁️ Cloud deployment
* 📂 Message storage in database
* 🔔 Notifications system

---

## 🏷️ Topics / Tags

```
java
socket-programming
chat-application
multithreading
client-server
networking
real-time-chat
```

---

## 👨‍💻 Author

**Yogesh Kumar Saini**


Give it a ⭐ on GitHub and share with others!
