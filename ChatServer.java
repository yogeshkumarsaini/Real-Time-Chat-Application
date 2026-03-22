import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {

    private static Map<String, String> users = new HashMap<>();
    private static Set<ClientHandler> clients = new HashSet<>();
    private static Map<String, Set<ClientHandler>> rooms = new HashMap<>();

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("🚀 Server started on port 5000...");

            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler client = new ClientHandler(socket);
                clients.add(client);
                new Thread(client).start(); // 🔥 Thread per client
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;
        private BufferedReader in;
        private PrintWriter out;
        private String username;

        public ClientHandler(Socket socket) {
            try {
                this.socket = socket;
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void run() {
            try {
                login();

                String msg;
                while ((msg = in.readLine()) != null) {

                    // 🧾 ROOM CHAT
                    if (msg.startsWith("/room")) {
                        String[] parts = msg.split(" ", 3);

                        if (parts.length < 3) {
                            out.println("❌ Usage: /room roomName message");
                            continue;
                        }

                        String room = parts[1];
                        String message = parts[2];

                        joinRoom(room);
                        sendToRoom(room, "👥 [" + room + "] " + username + ": " + message);

                    } else {
                        broadcast("💬 " + username + ": " + msg);
                    }
                }

            } catch (Exception e) {
                System.out.println("❌ " + username + " disconnected");
            } finally {
                try {
                    clients.remove(this);
                    socket.close();
                } catch (Exception e) {}
            }
        }

        // 🔐 LOGIN SYSTEM
        private void login() throws IOException {
            out.println("Enter username:");
            username = in.readLine();

            out.println("Enter password:");
            String password = in.readLine();

            synchronized (users) {
                if (!users.containsKey(username)) {
                    users.put(username, password);
                    out.println("✅ Registered successfully!");
                } else if (!users.get(username).equals(password)) {
                    out.println("❌ Wrong password. Disconnecting...");
                    socket.close();
                    return;
                } else {
                    out.println("✅ Login successful!");
                }
            }

            broadcast("🟢 " + username + " joined the chat");
        }

        // 🌍 GLOBAL CHAT
        private void broadcast(String msg) {
            for (ClientHandler client : clients) {
                client.out.println(msg);
            }
        }

        // 🧾 JOIN ROOM
        private void joinRoom(String room) {
            rooms.putIfAbsent(room, new HashSet<>());
            rooms.get(room).add(this);
        }

        // 🧾 ROOM MESSAGE
        private void sendToRoom(String room, String msg) {
            Set<ClientHandler> roomClients = rooms.get(room);
            if (roomClients != null) {
                for (ClientHandler client : roomClients) {
                    client.out.println(msg);
                }
            }
        }
    }
}