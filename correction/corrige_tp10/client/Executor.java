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
package corrige_tp10.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * A class to run an external process.
 *
 * @author Alain Lebret
 * @version 1.0
 */
public class Executor {

    /**
     * The external process to execute.
     */
    private Process process_;
    /**
     * Last merged stdout/stderr output.
     */
    private String lastOutput_ = "";

    /**
     * Executes the external process.
     *
     * @param command The command to execute.
     * @see java.lang.Process
     * @see java.lang.Runtime
     */
    public void execute(String command) {
        if (command == null || command.trim().isEmpty()) {
            System.err.println("Commande vide.");
            return;
        }
        String[] parts = command.trim().split("\\s+");
        List<String> args = new ArrayList<String>();
        for (String part : parts) {
            if (!part.isEmpty()) {
                args.add(part);
            }
        }
        execute(args, 10);
    }

    /**
     * Executes a command line with timeout and merged stdout/stderr.
     *
     * @param command list of command tokens.
     * @param timeoutSeconds timeout in seconds.
     */
    public void execute(List<String> command, long timeoutSeconds) {
        if (command == null || command.isEmpty()) {
            System.err.println("Commande vide.");
            return;
        }
        try {
            ProcessBuilder builder = new ProcessBuilder(command);
            builder.redirectErrorStream(true);
            process_ = builder.start();
            boolean finished = process_.waitFor(timeoutSeconds, TimeUnit.SECONDS);
            if (!finished) {
                process_.destroyForcibly();
                System.err.println("Processus arrêté après timeout.");
            }

            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(process_.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append(System.lineSeparator());
                }
            }
            lastOutput_ = output.toString();
        } catch (IOException e) {
            System.err.println("Erreur en E/S : " + e);
        } catch (SecurityException e) {
            System.err.println("Atteinte à la sécurité : " + e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Exécution interrompue.");
        }
    }

    /**
     * Stops the external process.
     */
    public void terminate() {
        if (process_ != null && process_.isAlive()) {
            process_.destroy();
        }
    }

    public String getLastOutput() {
        return lastOutput_;
    }
}
