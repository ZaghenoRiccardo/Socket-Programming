import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.time.LocalDate;

public class Server {

    private static final int RECEIVE_PORT = 1310;

    public static void main(String[] args) throws IOException {
        try (DatagramSocket socket = new DatagramSocket(RECEIVE_PORT)) {
            byte[] buf = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buf, buf.length);

            System.out.println("Receiver: starting on port " + RECEIVE_PORT);
            socket.receive(packet);

            String date = LocalDate.now().toString();
            System.out.println(date);

            byte[] data = date.getBytes();
            DatagramPacket reply = new DatagramPacket(data, data.length, packet.getAddress(), packet.getPort());

            socket.send(reply);
        }
    }
}
