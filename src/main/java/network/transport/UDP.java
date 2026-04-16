package network.transport;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UDP {
    public static void main(String[] args) {
        final int PORT = 8081;
        final ExecutorService executorService = Executors.newFixedThreadPool(3);

        try (DatagramSocket socket = new DatagramSocket(PORT)){
            System.out.println("UDP server is listening on port: " + PORT);

            while (true) {
                byte[] receiveBuffer = new byte[1024];
                DatagramPacket receivedPacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(receivedPacket);


                executorService.submit(() -> handleClient(socket, receivedPacket));
            }

        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void handleClient(DatagramSocket socket, DatagramPacket receivedPacket) {
        String message = new String(receivedPacket.getData(), 0, receivedPacket.getLength());
        System.out.println("Received message from client : " + message);

        String responseMessage = "Hello from UDP server\n";
        byte[] sendData = responseMessage.getBytes();
        DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length,
                receivedPacket.getAddress(), receivedPacket.getPort());
        try {
            socket.send(sendPacket);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
