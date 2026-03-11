package test.corrige_tp01;

import corrige_tp01.Calculator;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorTest {
    @Test
    public void solveValidOperationWithSpaces() {
        Calculator calc = new Calculator();
        calc.solve(" 1.5   +   2.5 ");
        assertFalse(calc.hasError());
        assertEquals(4.0, calc.getResult(), 1e-9);
    }

    @Test
    public void solveInvalidOperationSetsError() {
        Calculator calc = new Calculator();
        calc.solve("bonjour");
        assertTrue(calc.hasError());
        assertTrue(calc.getErrorMessage().length() > 0);
        assertTrue(Double.isNaN(calc.getResult()));
    }

    @Test
    public void solveDivisionByZeroSetsError() {
        Calculator calc = new Calculator();
        calc.solve("5/0");
        assertTrue(calc.hasError());
        assertEquals("Division par zéro impossible.", calc.getErrorMessage());
        assertTrue(Double.isNaN(calc.getResult()));
    }
}
