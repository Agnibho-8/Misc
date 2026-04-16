package network;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.security.KeyManagementException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Security;
import java.security.Signature;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import org.bouncycastle.jce.ECNamedCurveTable;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECNamedCurveParameterSpec;

public class Client {
    private static URI targetUri;

    public static void main(String[] args) throws InterruptedException {
        String uriParameter = System.getProperty("client.uri", "https://localhost:7001/wildfly-echo-server-1.1/rest/sqeping/text");
        targetUri = URI.create(uriParameter);
        while (true) {
            Thread.sleep(2000);
            ecc();
        }
    }

    private static void ecc() {
        try {
            ECNamedCurveParameterSpec ecSpec = ECNamedCurveTable.getParameterSpec("prime192v1");
            Security.addProvider(new BouncyCastleProvider());
            KeyPairGenerator g = KeyPairGenerator.getInstance("ECDSA", "BC");
            g.initialize(ecSpec, new SecureRandom());
            KeyPair pair = g.generateKeyPair();
            System.out.println("Provider Name :BC");
            PublicKey pubKey = pair.getPublic();
            PrivateKey prikey = pair.getPrivate();
            byte[] inputData = new byte[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
            Signature sig = Signature.getInstance("ECDSA", "BC");
            sig.initSign(prikey);
            sig.update(inputData);
            byte[] signatureBytes = sig.sign();
            System.out.println("Sign byte arry:" + Arrays.toString(signatureBytes));
            sig.initVerify(pubKey);
            sig.update(inputData);
            System.out.println("VERIFY :" + sig.verify(signatureBytes));
        } catch (Exception var8) {
            var8.printStackTrace();
        }
    }
}
