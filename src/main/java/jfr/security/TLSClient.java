package jfr.security;

import javax.net.ssl.*;
import java.io.*;
import java.security.KeyStore;

public class TLSClient {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 9999;
    private static final String TRUSTSTORE_PATH = "/Users/ahomchow/codebase/personal/Misc/src/main/java/jfr/security/clientTruststore.jks";
    private static final String TRUSTSTORE_PASSWORD = "password";

    public static void main(String[] args) {
        try {
            SSLContext sslContext = SSLContext.getInstance("TLS");
            KeyStore trustStore = KeyStore.getInstance("JKS");
            trustStore.load(new FileInputStream(TRUSTSTORE_PATH), TRUSTSTORE_PASSWORD.toCharArray());

            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(trustStore);

            sslContext.init(null, trustManagerFactory.getTrustManagers(), null);

            SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
            SSLSocket socket = (SSLSocket) sslSocketFactory.createSocket(SERVER_HOST, SERVER_PORT);

            for (int i = 0; i < 9000_000; i++) {
                // Send a request to the server
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
                String request = "Hi";
                System.out.println("Sending request to server: " + request);
                writer.write(request + "\n");
                writer.flush();

                // Receive and print the response
                BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String response = reader.readLine();
                System.out.println("Received response from server: " + response);
            }
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
