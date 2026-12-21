import java.net.*;

public class UDPClient {
    public static void main(String[] args) throws Exception {
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress host = InetAddress.getByName("localhost");
            byte[] data = "Hello from UDP client".getBytes();
            socket.send(new DatagramPacket(data, data.length, host, 6000));

            byte[] reply = new byte[1024];
            DatagramPacket packet = new DatagramPacket(reply, reply.length);
            socket.receive(packet);
            System.out.println("Server: " +
                    new String(packet.getData(), 0, packet.getLength()));
        }
    }
}
