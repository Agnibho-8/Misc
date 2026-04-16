package jfr.security;

import javax.net.ssl.*;
import java.io.*;
import java.net.Socket;
import java.security.KeyStore;

public class TLSServer {

    private static final int PORT = 9999;
    private static final String KEYSTORE_PATH = "/Users/ahomchow/codebase/personal/Misc/src/main/java/jfr/security/serverKeystore.jks";
    private static final String KEYSTORE_PASSWORD = "password";

    public static void main(String[] args) {
        try {
            SSLContext sslContext = SSLContext.getInstance("TLS");
            KeyStore keyStore = KeyStore.getInstance("JKS");
            keyStore.load(new FileInputStream(KEYSTORE_PATH), KEYSTORE_PASSWORD.toCharArray());

            KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
            keyManagerFactory.init(keyStore, KEYSTORE_PASSWORD.toCharArray());

            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(keyStore);

            sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), null);

            SSLServerSocketFactory sslServerSocketFactory = sslContext.getServerSocketFactory();
            SSLServerSocket serverSocket = (SSLServerSocket) sslServerSocketFactory.createServerSocket(PORT);

            System.out.println("Server is listening on port " + PORT);
            SSLSocket clientSocket = (SSLSocket) serverSocket.accept();
            System.out.println("Client connected: " + clientSocket.getInetAddress());
            handleClient(clientSocket);
        } catch (Exception e) {
            e.printStackTrace();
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

