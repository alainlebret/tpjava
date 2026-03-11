public class Calculator {
    private final MathematicalOperation operation = new MathematicalOperation();

    public void solve(String expression) {
        // TODO: convertir OperationException en message pedagogique
        throw new UnsupportedOperationException("TODO TP02");
    }

    @Override
    public String toString() {
        return operation.toString();
    }
}
