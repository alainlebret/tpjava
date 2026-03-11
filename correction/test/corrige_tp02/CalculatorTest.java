package test.corrige_tp02;

import corrige_tp02.Calculator;
import corrige_tp02.CalculatorException;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorTest {
    @Test
    public void solveValidOperation() {
        Calculator calc = new Calculator();
        calc.solve("2 + 3");
        assertTrue(calc.toString().contains("2+3 = 5.0"));
    }

    @Test
    public void solveInvalidOperationThrowsBusinessException() {
        Calculator calc = new Calculator();
        try {
            calc.solve("abc");
            fail("Une CalculatorException était attendue.");
        } catch (CalculatorException e) {
            assertTrue(e.getMessage().startsWith("Opération invalide"));
            assertEquals(e.getMessage(), calc.getLastErrorMessage());
        }
    }
}
