package network;

import org.apache.commons.lang3.SystemUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

class BackupHostDnsConfig {
    public static void main(String[] args) {
        System.out.println("Copying /etc/hosts to /etc/hosts.backup");
        if (SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
            try {
                var hostfile = Files.copy(Paths.get("/etc/hosts"), Paths.get("/tmp/hosts.backup"),
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
