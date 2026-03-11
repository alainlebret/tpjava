package tp02.exemples_generiques.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tp02.exemples_generiques.IntegerList;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class IntegerListTest {
    static final Logger LOGGER = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    static IntegerList list = new IntegerList();

    @BeforeEach
    public void setUp() {
        LOGGER.log(Level.INFO, "Testing class IntegerList");
        list.add(3);
        list.add(1);
        list.add(2);
    }

    @Test
    void getValuesAsArray() {
        Integer[] array = { 3, 1, 2 };
        assertArrayEquals(array, list.getValuesAsArray());
    }

}