package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {
    private final String IP = "172.29.9.111";
    private final int puerto = 5000;

    public String enviar (String mCliente) throws Exception{

        DatagramSocket socket = new DatagramSocket();
        InetAddress direccion = InetAddress.getByName(IP);

        byte[] buffer = mCliente.getBytes();
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length, direccion, puerto);
        socket.send(packet);

        byte[] buf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buf, buf.length);
        socket.receive(dp);

        String r = new String(dp.getData(), 0, dp.getLength());

        socket.close();

        return r;
    }
}