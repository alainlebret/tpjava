package corrige_tp09.server;

import org.junit.Test;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TcpServerConcurrencyTest {
    @Test
    public void handlesTwoClientsConcurrently() throws Exception {
        int port;
        try (ServerSocket probe = new ServerSocket(0)) {
            port = probe.getLocalPort();
        }

        TcpServer server = new TcpServer(port, 2);
        Thread serverThread = new Thread(new Runnable() {
            @Override
            public void run() {
                server.serveForever();
            }
        });
        serverThread.start();

        CountDownLatch latch = new CountDownLatch(2);
        List<String> responses = new ArrayList<String>();

        Runnable client1 = new Runnable() {
            @Override
            public void run() {
                try (Socket socket = new Socket("127.0.0.1", port)) {
                    ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
                    ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
                    output.writeObject("2+3");
                    output.flush();
                    synchronized (responses) {
                        responses.add((String) input.readObject());
                    }
                    output.writeObject("fin");
                    output.flush();
                } catch (Exception ignored) {
                } finally {
                    latch.countDown();
                }
            }
        };
        Runnable client2 = new Runnable() {
            @Override
            public void run() {
                try (Socket socket = new Socket("127.0.0.1", port)) {
                    ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
                    ObjectInputStream input = new ObjectInputStream(socket.getInputStream());
                    output.writeObject("5*2");
                    output.flush();
                    synchronized (responses) {
                        responses.add((String) input.readObject());
                    }
                    output.writeObject("fin");
                    output.flush();
                } catch (Exception ignored) {
                } finally {
                    latch.countDown();
                }
            }
        };

        new Thread(client1).start();
        new Thread(client2).start();
        latch.await();

        server.shutdown();
        serverThread.join(2000);

        assertEquals(2, responses.size());
        assertTrue(responses.get(0).contains("="));
        assertTrue(responses.get(1).contains("="));
    }
}
