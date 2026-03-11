package tp03.exercice3.test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tp03.exercice3.Vigenere;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

class VigenereTest {
    static final Logger LOGGER = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    @BeforeEach
    void setUp() {
        LOGGER.log(Level.INFO, "Testing class Vigenere");
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void cipher() {
    }

    @Test
    void uncipher() throws IOException {
        String BASENAME = "divers/tp03/exercice3/ressources";
        String TEXT_FILENAME = "poemeChiffre.txt";
        String KEYWORD_FILENAME = "cle.txt";

        String passphrase;
        String uncipher;
        BufferedReader reader;
        BufferedReader keyReader;

        LOGGER.log(Level.INFO, "Uncipher method");
        reader = new BufferedReader(new FileReader(BASENAME + "/" + TEXT_FILENAME));
        keyReader = new BufferedReader(new FileReader(BASENAME + "/" + KEYWORD_FILENAME));
        passphrase = keyReader.readLine();
        LOGGER.log(Level.INFO, "Keyword: " + passphrase);
        Vigenere v = new Vigenere(null, null, passphrase);

        StringBuilder sb = new StringBuilder();
        String line = reader.readLine();

        while (line != null) {
            line = line.toUpperCase();
            sb.append(line);
            sb.append("\n");
            line = reader.readLine();
        }
        reader.close();
        keyReader.close();

        uncipher = v.uncipher(sb.toString());
        LOGGER.log(Level.INFO, uncipher);

    }
}