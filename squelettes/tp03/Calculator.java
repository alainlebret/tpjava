public class Calculator {
    private final MathematicalOperation[] operations;
    private int index;

    public Calculator(int memorySize) {
        this.operations = new MathematicalOperation[memorySize];
        this.index = 0;
    }

    public void solve(String expression) {
        // TODO: inserer une operation dans le tampon circulaire
        // TODO: gerer index = (index + 1) % operations.length
        throw new UnsupportedOperationException("TODO TP03");
    }
}
