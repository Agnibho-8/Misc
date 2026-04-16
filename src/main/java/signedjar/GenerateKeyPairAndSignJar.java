package signedjar;

import jdk.security.jarsigner.JarSigner;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.x509.X509V3CertificateGenerator;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.jar.JarEntry;
import java.util.jar.JarOutputStream;
import java.util.zip.ZipFile;

public class GenerateKeyPairAndSignJar {


    private static final String CERTIFICATE_ALIAS = "drs";
    private static final String CERTIFICATE_ALGORITHM = "RSA";
    private static final String CERTIFICATE_DN = "cn=ahomchow-in.us.oracle.com, ou=Oracle, o=Oracle, c=IN";
    private static final String CERTIFICATE_NAME = "drs_key";
    private static final int CERTIFICATE_BITS = 2048;

    static { Security.addProvider(new BouncyCastleProvider());  }

    //   https://github.com/abdulwaheed18/Self-Signed-Certificate/blob/master/src/com/waheed/create/certificate/SelfSignedCertificate.java
    public static void main(String[] args) throws Exception {
        // Generate a key pair
        KeyPair keyPair = generateKeyPair();
        for (int i = 0; i < 50; i++) {
            // Create a JAR file
            System.out.println("Create file");
            createJarFile("/Users/ahomchow/Downloads/tmpjars/drs" + i + ".jar", "/Users/ahomchow/Downloads/DRS/ruleset.xml");

            // Sign the JAR file
            System.out.println("Sign!!!");
            signJarFile("/Users/ahomchow/Downloads/tmpjars/drs" + i + ".jar", keyPair);

            Thread.sleep(2000);
        }
    }

    private static KeyPair generateKeyPair() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(CERTIFICATE_ALGORITHM);
        keyPairGenerator.initialize(CERTIFICATE_BITS, new SecureRandom());
        KeyPair keyPair = keyPairGenerator.generateKeyPair();

        return keyPair;
    }

    private static void createJarFile(String jarFileName, String xmlFilePath) throws Exception {
        try (JarOutputStream jarOutputStream = new JarOutputStream(new FileOutputStream(jarFileName))) {
            // Create an entry for a file in the JAR
            JarEntry entry = new JarEntry("ruleset.xml");
            jarOutputStream.putNextEntry(entry);

            // Write the content of the file to the JAR (replace with your content)
            ///Users/ahomchow/Downloads/DRS/ruleset.xml
            Path path = Path.of(xmlFilePath);
            byte[] xmlContent = Files.readAllBytes(path);
            jarOutputStream.write(xmlContent);
            jarOutputStream.closeEntry();
        }
    }

    private static void signJarFile(String jarFileName, KeyPair keyPair) throws Exception {
        // Generate a self-signed certificate
        X509Certificate certificate = generateSelfSignedCertificate(keyPair);

        KeyStore.PrivateKeyEntry privateKeyEntry = new KeyStore.PrivateKeyEntry(keyPair.getPrivate(), new X509Certificate[]{certificate});

        // Create a JAR signer
        JarSigner jarSigner = new JarSigner.Builder(privateKeyEntry)
                .tsa(new URI("http://sha256timestamp.ws.symantec.com/sha256/timestamp"))
                .build();
        try (OutputStream outputStream = new FileOutputStream("/Users/ahomchow/Downloads/signed_drs.jar")) {
            ZipFile file = new ZipFile(jarFileName);

            jarSigner.sign(file, outputStream);
        }
    }

    private static X509Certificate generateSelfSignedCertificate(KeyPair keyPair) throws Exception {
        X509Certificate cert = null;

        // GENERATE THE X509 CERTIFICATE
        X509V3CertificateGenerator v3CertGen =  new X509V3CertificateGenerator();
        v3CertGen.setSerialNumber(BigInteger.valueOf(System.currentTimeMillis()));
        v3CertGen.setIssuerDN(new X509Principal(CERTIFICATE_DN));
        v3CertGen.setNotBefore(new Date(System.currentTimeMillis() - 1000L * 60 * 60 * 24));
        v3CertGen.setNotAfter(new Date(System.currentTimeMillis() + (1000L * 60 * 60 * 24 * 365*10)));
        v3CertGen.setSubjectDN(new X509Principal(CERTIFICATE_DN));
        v3CertGen.setPublicKey(keyPair.getPublic());
        v3CertGen.setSignatureAlgorithm("SHA256WithRSAEncryption");
        cert = v3CertGen.generateX509Certificate(keyPair.getPrivate());
        return cert;
    }
}
