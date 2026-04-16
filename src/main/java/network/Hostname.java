package network;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class Hostname {
    public static void main(String[] args) throws UnknownHostException {
        String host = InetAddress.getLocalHost().getHostName();
        InetAddress[] inetAddresses = InetAddress.getAllByName(host);
        Set<String> hostnames = new HashSet<>();
        Set<String> ipAddresses = new HashSet<>();
        Set<String> fqdns = new HashSet<>();
        Arrays.stream(inetAddresses)
                .filter(ip -> !(ip instanceof Inet6Address))
                .forEach(ip4 -> {
                    Optional.ofNullable(ip4.getHostName()).ifPresent(hostnames::add);
                    Optional.ofNullable(ip4.getHostAddress()).ifPresent(ipAddresses::add);
                    Optional.ofNullable(ip4.getCanonicalHostName()).ifPresent(fqdns::add);
                });
        System.err.println(hostnames);
        System.err.println(ipAddresses);
        System.err.println(fqdns);
    }
}
