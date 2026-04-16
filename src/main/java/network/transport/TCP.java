package network.transport;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TCP {
    public static void main(String[] args) {
        final int PORT = 8080;
        final ExecutorService executorService = Executors.newFixedThreadPool(3);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("TCP server is listening on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                // Use a thread to handle the client
                executorService.submit(() -> handleClient(clientSocket));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void handleClient(Socket clientSocket) {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            // Keep reading messages from the client until it sends "exit"
            String message;
            while ((message = reader.readLine()) != null && !message.equals("exit")) {
                System.out.println("Received message from client: " + message);

                // Respond to the client
                clientSocket.getOutputStream().write("Hello\n".getBytes());
            }

            System.out.println("Client disconnected: " + clientSocket.getInetAddress());

            // Close the client socket
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception appropriately in a production environment
        }
    }
}
