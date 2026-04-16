package userpriviledges;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class NonRootUser {
    public static void main(String[] args) throws Exception {
//        getNonRootUserViaLogback();
        getNonRootUserViaSudoUser();
    }


    public static String getNonRootUserViaLogback() throws Exception {
        Process process = new ProcessBuilder("logname").start();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line = reader.readLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
        }
        throw new IllegalStateException("Unable to determine non-root user.");
    }

    public static void getNonRootUserViaSudoUser() {
        String nonRootUser = System.getenv("SUDO_USER");
        if (nonRootUser == null || nonRootUser.isEmpty()) {
            throw new IllegalStateException("Non-root user could not be determined. Ensure this program is run via sudo.");
        }
        System.out.println("Detected non-root user: {}" + nonRootUser);
    }
}
