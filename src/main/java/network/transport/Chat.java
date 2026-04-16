package network.transport;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BiFunction;

public class Chat {
    final static ExecutorService executor = Executors.newFixedThreadPool(2);

    private static List<Client> clients = new ArrayList<>();

    private static BiFunction<String, Integer, Client> findClient = (add, port) ->
            clients.stream()
                    .filter(client -> client.address().equals(add) && client.port() == port)
                    .findFirst()
                    .orElse(new Client(add, port));

    private record Client(String address, int port) {

        private void doChat(DatagramPacket packet, DatagramSocket socket) throws IOException {
            // One thread to chat with one client
            String message = new String(packet.getData(), 0, packet.getLength());
            while (!message.equals("bye")) {
                System.out.println("Received from client : " + address() + " " + port() + " Message : " + message);
                respond(socket, packet);

                byte[] buffer = new byte[1024];
                packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);
                message = new String(packet.getData(), 0, packet.getLength());
            }
        }
    }

    public static void main(String[] args) {
        final int PORT = 8081;
        final DatagramSocket socket;
        try {
            socket = new DatagramSocket(PORT);
            System.out.println("UDP server started on port " + PORT);
            while (true) {
                receive(socket);
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static byte[] readLine() throws IOException {
        Scanner scanner = new Scanner(System.in);
        return (scanner.nextLine() + "\n").getBytes();
    }

    private static void receive(DatagramSocket socket) throws IOException {
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.receive(packet);
        Client client = findClient.apply(packet.getAddress().getHostAddress(), packet.getPort());
        if (!clients.contains(client)) {
            clients.add(client);
        }
        executor.submit(() -> {
            try {
                client.doChat(packet, socket);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private static void respond(DatagramSocket socket, DatagramPacket packet) throws IOException {
        var resp = readLine();
        DatagramPacket response = new DatagramPacket(resp, resp.length, packet.getAddress(), packet.getPort());
        socket.send(response);
    }
}
