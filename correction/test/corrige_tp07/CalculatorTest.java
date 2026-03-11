package test.corrige_tp07;

import corrige_tp07.server.Calculator;
import org.junit.Test;

import static org.junit.Assert.*;

public class CalculatorTest {
    @Test
    public void keepsOnlyLastOperationsInCircularBuffer() {
        Calculator calc = new Calculator(3);
        calc.solve("1+1");
        calc.solve("2+2");
        calc.solve("3+3");
        calc.solve("4+4");

        String content = calc.toString();
        assertTrue(content.contains("4+4 = 8.0"));
        assertFalse(content.contains("1+1 = 2.0"));
    }
}
