import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entrer une operation (ou fin)");
        while (true) {
            String line = scanner.nextLine();
            if ("fin".equalsIgnoreCase(line)) {
                break;
            }
            // TODO: appeler calculator.solve(line) et afficher resultat/erreur
        }
    }
}
