import java.net.*;

public class UDPServer {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket(6000)) {
            byte[] data = new byte[1024];
            DatagramPacket packet = new DatagramPacket(data, data.length);
            System.out.println("UDP server waiting...");
            socket.receive(packet);
            String msg = new String(packet.getData(), 0, packet.getLength());
            System.out.println("Client: " + msg);

            byte[] reply = "Hello from UDP server".getBytes();
            socket.send(new DatagramPacket(reply, reply.length,
                    packet.getAddress(), packet.getPort()));
        }
    }
}
