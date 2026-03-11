package corrige_tp08.server;

import org.junit.Test;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import static org.junit.Assert.assertTrue;

public class TcpServerTest {
    @Test
    public void singleClientServerResponds() throws Exception {
        int port;
        try (ServerSocket probe = new ServerSocket(0)) {
            port = probe.getLocalPort();
        }

        TcpServer server = new TcpServer(port);
        Thread serverThread = new Thread(new Runnable() {
            @Override
            public void run() {
                server.provideService();
            }
        });
        serverThread.start();

        String response;
        try (Socket socket = new Socket("127.0.0.1", port)) {
            ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
            ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
            output.writeObject("1+2");
            output.flush();
            response = (String) input.readObject();
            output.writeObject("fin");
            output.flush();
        }

        serverThread.join(2000);
        assertTrue(response.contains("1+2 = 3.0"));
    }
}
