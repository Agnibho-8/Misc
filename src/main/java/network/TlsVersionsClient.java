package network;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

public class TlsVersionsClient {

    public static void main(String[] args) throws IOException, InterruptedException, NoSuchAlgorithmException, KeyManagementException {
        try {
            String serverUrl = "https://localhost:8443/simpleB-echo-server-1.1/rest/sqeping/text";

            // Supported TLS/SSL versions
//            String[] tlsVersions = {"TLSv1", "TLSv1.1", "TLSv1.2", "TLSv1.3", "SSLv3"};

            // Set the system property dynamically at runtime
//            System.setProperty("jdk.tls.client.protocols", "TLSv1.1");
//            System.setProperty("https.protocols", "TLSv1.1");


            System.setProperty("javax.net.ssl.trustStorePassword", "changeit");

            SSLContext sslContext = SSLContext.getInstance("TLSv1.1");
            sslContext.init(null, new TrustManager[] { new TrustAllManager() }, new java.security.SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());

            // Create URL object
            URL url = new URL(serverUrl);

            // Open HTTPS connection
            HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();

            while (true) {
                // Get the response code
                int responseCode = connection.getResponseCode();
                System.out.println("Response Code: " + responseCode);

                // Read the response
                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String line;
                StringBuilder response = new StringBuilder();

                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                // Print the response
                System.out.println("Response: " + response.toString());


                Thread.sleep(5000);
            }
            // Close the connection
//            connection.disconnect();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Reset the system properties to their default values
            System.clearProperty("jdk.tls.client.protocols");
            System.clearProperty("https.protocols");
        }
    }

    public static class TrustAllManager implements X509TrustManager {
        public void checkClientTrusted(X509Certificate[] chain, String authType) {}

        public void checkServerTrusted(X509Certificate[] chain, String authType) {}

        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }
}


