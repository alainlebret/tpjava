package tp02.exemples_generiques.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tp02.exemples_generiques.AnyTypeList;

import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class AnyTypeListTest {
    static final Logger LOGGER = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    static AnyTypeList<Double> list1 = new AnyTypeList<>();
    static AnyTypeList<String> list2 = new AnyTypeList<>();

    @BeforeEach
    public void setUp() {
        LOGGER.log(Level.INFO, "Testing class AnyTypeList");

        LOGGER.log(Level.INFO, "With real numbers first");
        list1.add(3.3);
        list1.add(1.2);
        list1.add(2.8);

        LOGGER.log(Level.INFO, "And strings then...");
        list2.add("Bienvenue");
        list2.add("à");
        list2.add("Caen");
    }

    @Test
    void getValuesAsArray() {
        Double[] array1 = { 3.3, 1.2, 2.8 };
        assertArrayEquals(array1, list1.getValuesAsArray());

        String[] array2 = { "Bienvenue", "à", "Caen" };
        assertArrayEquals(array2, list2.getValuesAsArray());
    }

}