package random;

import java.util.Arrays;

public class Rndm8 {
    public static void main(String[] args) {
        String cmd = """
                
                root             22192   0.0  0.5 45917140 151144 s002  S    11:59AM   0:02.57 /opt/jms-data/runtimes/include/jdk11/jdk-11.0.19.jdk/Contents/Home/bin/java -Dclient.uri=https://localhost:8443/simpleB-echo-server-1.1/rest/sqeping/text -Djdk.tls.client.protocols=TLSv1.2 -Dhttps.protocols=TLSv1.2 -Djava.security.debug=properties -Djava.security.disableSystemPropertiesFile=true -Druntime.timeout.min=60 -cp /opt/jms-data/apps/echo-client/lib/*:/opt/jms-data/apps/echo-client/echo-client-1.0-SNAPSHOT.jar com.oracle.aj.echoclient.Client
                """;

        Arrays.stream(cmd.split(" (?=-)")).forEach(System.out::println);
    }
}
