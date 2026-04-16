package network;

import jdk.management.jfr.RemoteRecordingStream;

import javax.management.MBeanServerConnection;
import javax.management.remote.JMXConnector;
import javax.management.remote.JMXConnectorFactory;
import javax.management.remote.JMXServiceURL;
import java.io.IOException;
import java.net.MalformedURLException;

public class X509Trial {
    public static void main(String[] args) throws IOException {
        String host = "com.example";
        int port = 7091;

        String url = "service:jmx:rmi:///jndi/rmi://" + host + ":" + port + "/jmxrmi";

        JMXServiceURL u = new JMXServiceURL(url);
        JMXConnector c = JMXConnectorFactory.connect(u);
        MBeanServerConnection connection = c.getMBeanServerConnection();

        try (RemoteRecordingStream stream = new RemoteRecordingStream(connection)) {
            stream.enable("jdk.X509Certificate").withStackTrace();
            stream.onEvent("jdk.X509Certificate", System.out::println);
            stream.start();
        }
    }
}
