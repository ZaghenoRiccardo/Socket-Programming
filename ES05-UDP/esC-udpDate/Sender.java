import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.time.LocalDate;

public class Sender {

    private static final String DEST_IP = "127.0.0.1";
    private static final int DEST_PORT = 1310;

    public static void main(String[] args) throws IOException {
        DatagramSocket socket = new DatagramSocket();

        String message = "Hello Message using UDP";
        byte[] data = message.getBytes();
        InetAddress destIpAddr = InetAddress.getByName(DEST_IP);

        System.out.println("Sender: sending to port " + DEST_PORT);
        DatagramPacket sendPacket = new DatagramPacket(data, data.length, destIpAddr, DEST_PORT);
        socket.send(sendPacket);

        byte[] buf = new byte[1024];
        DatagramPacket reply = new DatagramPacket(buf, buf.length);
        socket.receive(reply);

        String dateStr = new String(reply.getData(), 0, reply.getLength());
        System.out.println(dateStr);

        LocalDate date = LocalDate.parse(dateStr);
        System.out.println(date);

        socket.close();
    }
}
