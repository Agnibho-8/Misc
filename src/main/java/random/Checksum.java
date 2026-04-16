package random;

import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Checksum {
    public static void main(String[] args) throws NoSuchAlgorithmException, IOException {
        Path filePath = Path.of("/Users/ahomchow/Downloads/DRS/DeploymentRuleSet.jar");

        byte[] data = Files.readAllBytes(Paths.get(filePath.toUri()));
        byte[] hash = MessageDigest.getInstance("SHA-256").digest(data);
        String checksum = new BigInteger(1, hash).toString(16);

        System.out.println(checksum);
    }
}
