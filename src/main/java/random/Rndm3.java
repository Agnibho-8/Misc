package random;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Rndm3 {
    public static void main(String[] args) {
        Path path = Paths.get("Rndm3.java").toAbsolutePath();
        System.out.println(path.toString());

        System.out.println(Long.toString(System.currentTimeMillis(), Character.MAX_RADIX));
    }
}
