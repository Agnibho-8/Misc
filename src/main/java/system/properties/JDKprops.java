package system.properties;

import java.lang.reflect.Field;
import java.security.Security;
import java.util.Properties;

public class JDKprops {
    public static void main(String[] args) throws IllegalAccessException, NoSuchFieldException {
        String certDisabled = Security.getProperty("jdk.certpath.disabledAlgorithms");
        String tlsDisabled = Security.getProperty("jdk.tls.disabledAlgorithms");

        System.out.println(certDisabled);
        System.out.println(tlsDisabled);
    }
}
