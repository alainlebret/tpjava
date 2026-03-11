package corrige_tp02;

/**
 * Runtime exception raised by the calculator when user input is invalid.
 */
public class CalculatorException extends RuntimeException {
    public CalculatorException(String message) {
        super(message);
    }
}
