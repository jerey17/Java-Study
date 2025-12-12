package UDPSocket;

import java.io.IOException;
import java.net.SocketException;

public class UDPServer {
    private int sendPort;
    private int recvPort;

    public UDPServer(int sendPort, int recvPort) throws SocketException, IOException{
        this.sendPort = sendPort;
        this.recvPort = recvPort;
    }

    private void start() throws Exception{
        byte[] buf = new byte[256];

        String msg = new String(packet.getData()).trim();
    }
}
