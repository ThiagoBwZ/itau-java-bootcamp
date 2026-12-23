import java.util.Scanner;

public class ValidacaoCodigoBancario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String codigoInformado = scanner.nextLine();
        String codigoEsperado = scanner.nextLine();

        // Compara os dois textos exatamente como foram lidos (case-sensitive).
        System.out.println(codigoInformado.equals(codigoEsperado) ? "ACESSO LIBERADO" : "ACESSO NEGADO");

        scanner.close();
    }
}
