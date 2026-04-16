package network;

import jdk.jfr.EventSettings;
import jdk.jfr.Recording;

import java.net.HttpURLConnection;
import java.net.URL;
import java.security.cert.Certificate;

public class JfrCertificateExample {

    public static void main(String[] args) {
        Recording recording = new Recording();
        recording.enable("X509Certificates");
        recording.start();

    }
}