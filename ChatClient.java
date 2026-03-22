import java.io.*;
import java.net.*;

public class ChatClient {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);

            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));
            BufferedReader serverInput = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // 🔥 THREAD → RECEIVE MESSAGES
            Thread receiveThread = new Thread(() -> {
                try {
                    String msg;
                    while ((msg = serverInput.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (Exception e) {}
            });
            receiveThread.start();

            // SEND MESSAGES
            String message;
            while ((message = userInput.readLine()) != null) {

                // ❤️ EMOJI SUPPORT
                message = message.replace(":)", "😊")
                                 .replace(":(", "😢")
                                 .replace("<3", "❤️")
                                 .replace(":fire:", "🔥")
                                 .replace(":lol:", "😂");

                out.println(message);
            }

        } catch (Exception e) {
            System.out.println("❌ Unable to connect to server");
        }
    }
}