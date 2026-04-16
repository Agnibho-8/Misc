package network;

import java.math.BigInteger;
import java.security.*;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Date;

import javax.crypto.Cipher;
import javax.security.auth.x500.X500Principal;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.x509.X509V3CertificateGenerator;

public class X509CertificateExample {

    public static void main(String[] args) throws Exception {

        while (true)
            run();
    }
    public static void run() throws Exception{
        Security.addProvider(new BouncyCastleProvider());

        // Generate a key pair
        KeyPair keyPair = generateKeyPair();

        // Generate X.509 certificate
        X509Certificate cert = generateX509Certificate(keyPair);

        // Get the public key from the certificate
        PublicKey publicKey = cert.getPublicKey();

        // Get the private key from the key pair
        PrivateKey privateKey = keyPair.getPrivate();

        // Message to be encrypted
        String originalMessage = "Hello, X.509!";

        // Encrypt the message with the public key
        byte[] encryptedMessage = encrypt(originalMessage, publicKey);

        System.out.println("Encrypted Message: " + new String(encryptedMessage));

        // Decrypt the message with the private key
        String decryptedMessage = decrypt(encryptedMessage, privateKey);

        System.out.println("Decrypted Message: " + decryptedMessage);
    }

    private static KeyPair generateKeyPair() throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(1024); // You can adjust the key size
        return keyPairGenerator.generateKeyPair();
    }

    private static X509Certificate generateX509Certificate(KeyPair keyPair) throws Exception {
        // Generate a self-signed X.509 certificate
        X500Principal subjectName = new X500Principal("CN=MyCertificate");
        BigInteger serialNumber = BigInteger.valueOf(System.currentTimeMillis());
        Date startDate = new Date();
        Date endDate = new Date(startDate.getTime() + 365 * 24 * 60 * 60 * 1000); // 1 year validity

        X509Certificate cert = CertificateGenerator.generateSelfSignedCertificate(
                subjectName, serialNumber, startDate, endDate, keyPair);

        return cert;
    }

    private static byte[] encrypt(String message, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        return cipher.doFinal(message.getBytes());
    }

    private static String decrypt(byte[] encryptedMessage, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(encryptedMessage);
        return new String(decryptedBytes);
    }

    // Helper class to generate a self-signed certificate
    private static class CertificateGenerator {
        public static X509Certificate generateSelfSignedCertificate(X500Principal subject, BigInteger serialNumber,
                                                                    Date startDate, Date endDate, KeyPair keyPair) throws Exception {
            Security.addProvider(new BouncyCastleProvider());

            X509Certificate cert = null;
            try {
                CertificateFactory cf = CertificateFactory.getInstance("X.509");

                X509V3CertificateGenerator certGen = new X509V3CertificateGenerator();
                certGen.setSerialNumber(serialNumber);
                certGen.setIssuerDN(subject);
                certGen.setSubjectDN(subject);
                certGen.setNotBefore(startDate);
                certGen.setNotAfter(endDate);
                certGen.setPublicKey(keyPair.getPublic());
                certGen.setSignatureAlgorithm("SHA256WithRSAEncryption");

                cert = certGen.generate(keyPair.getPrivate(), "BC");
            } catch (Exception e) {
                e.printStackTrace();
            }

            return cert;
        }
    }
}
