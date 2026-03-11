/*
 * Java programming laboratory work.
 *
 * Copyright (C) 2002-2018 Alain Lebret
 * ENSICAEN
 * 6 Bd Maréchal Juin
 * 14000 Caen, France
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */
package corrige_tp09.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * A multi-clients TCP server.
 *
 * @author Alain Lebret
 * @version 1.1
 */
class TcpServer {

    public final static Logger LOGGER = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    /**
     * The control socket that listens to clients on the port.
     */
    private ServerSocket receptionist_ = null;

    /**
     * Active services.
     */
    private final List<Service> services_;

    /**
     * Worker pool.
     */
    private final ExecutorService executor_;

    /**
     * Service counter.
     */
    private final AtomicInteger currentService_;

    /**
     * Creates a new TCP server using the given port and able to manage up to
     * {@code nbClients}.
     *
     * @param port       The communication port.
     * @param maxClients The max number of clients that can be accepted.
     */
    public TcpServer(int port, int maxClients) {
        services_ = new ArrayList<Service>();
        currentService_ = new AtomicInteger(0);
        executor_ = Executors.newFixedThreadPool(maxClients);

        // Creation of the control socket
        LOGGER.log(Level.INFO, "TcpServer - Démarrage du serveur");
        try {
            receptionist_ = new ServerSocket(port);
            LOGGER.log(Level.INFO, "TcpServer - Socket de contrôle activée");
        } catch (IOException exc) {
            LOGGER.log(Level.SEVERE, "TcpServer - Impossible de démarrer le serveur");
        }
        LOGGER.log(Level.INFO, "TcpServer - Serveur à l'écoute");
    }

    /**
     * Listens for a client and provide service.
     */
    public void listen() {
        LOGGER.log(Level.INFO, "TcpServer - Attente d'un client...");
        try {
            Socket socket = receptionist_.accept();
            int number = currentService_.getAndIncrement();
            Service service = new Service(socket, number);
            services_.add(service);
            LOGGER.log(Level.INFO, "TcpServer - Client connecté");
            executor_.submit(service);
            LOGGER.log(Level.INFO, "TcpServer - Service démarré");
            LOGGER.log(Level.INFO, "TcpServer - Service rendu");
        } catch (IOException exc) {
            LOGGER.log(Level.WARNING, "TcpServer:provideService() - problème de connexion");
        }
    }

    public void serveForever() {
        while (!executor_.isShutdown()) {
            listen();
        }
    }

    public void shutdown() {
        executor_.shutdownNow();
        if (receptionist_ != null && !receptionist_.isClosed()) {
            try {
                receptionist_.close();
            } catch (IOException e) {
                LOGGER.log(Level.WARNING, "TcpServer - Erreur de fermeture de la socket serveur");
            }
        }
    }

    /**
     * Returns the number of the current service.
     *
     * @return The current service number.
     */
    public int getCurrentService() {
        return currentService_.get();
    }

}
