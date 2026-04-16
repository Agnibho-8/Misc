package network;

import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.x509.X509V3CertificateGenerator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.*;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.TreeSet;

@SuppressWarnings("deprecation")
public class CertificateExample {

    public static void printAvailableSignatureAlgorithm() {
        TreeSet<String> algorithms = new TreeSet<>();
        for (Provider provider : Security.getProviders())
            for (Provider.Service service : provider.getServices())
                if (service.getType().equals("Signature"))
                    algorithms.add(service.getAlgorithm());
        for (String algorithm : algorithms)
            System.out.println(algorithm);
    }

    public static void main(String[] args) throws Exception {
//        printAvailableSignatureAlgorithm();
        while (true){
            run();
            Thread.sleep(2000);
        }
    }
    public static void run() throws Exception{

        KeyPair keyPair = generateKeyPair();
        X509Certificate certificate = generateSelfSignedCertificate(keyPair);

        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, null);
        keyStore.setCertificateEntry("alias", certificate);

        ByteArrayOutputStream keystoreStream = new ByteArrayOutputStream();
        char[] password = "keystorePassword".toCharArray();
        keyStore.store(keystoreStream, password);
        byte[] keystoreBytes = keystoreStream.toByteArray();

        KeyStore loadedKeyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        loadedKeyStore.load(new ByteArrayInputStream(keystoreBytes), password);

        Certificate loadedCertificate = loadedKeyStore.getCertificate("alias");

        System.out.println("Loaded Certificate:");
        System.out.println(loadedCertificate);
    }

    private static KeyPair generateKeyPair() throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024);
        return keyPairGenerator.generateKeyPair();
    }

    private static X509Certificate generateSelfSignedCertificate(KeyPair keyPair) throws Exception {
        X509Certificate cert;
        X509V3CertificateGenerator certGen = new X509V3CertificateGenerator();

        certGen.setSerialNumber(BigInteger.valueOf(System.currentTimeMillis()));
        certGen.setSubjectDN(new X509Principal("CN=Self-Signed Certificate"));
        certGen.setIssuerDN(new X509Principal("CN=Self-Signed Certificate"));
        certGen.setNotBefore(new java.util.Date(System.currentTimeMillis() - 1000L * 60 * 60 * 24 * 30));
        certGen.setNotAfter(new java.util.Date(System.currentTimeMillis() + (1000L * 60 * 60 * 24 * 365)));
        certGen.setPublicKey(keyPair.getPublic());
        certGen.setSignatureAlgorithm("SHA256withRSA");

        cert = certGen.generate(keyPair.getPrivate());

        return cert;
    }
}
