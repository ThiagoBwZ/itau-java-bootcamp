import java.util.Scanner;

public class ValidacaoOperacaoBancaria {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();

        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        boolean operacaoValida = "DEPOSITO".equals(operacao)
                || "SAQUE".equals(operacao)
                || "TRANSFERENCIA".equals(operacao);

        System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }
}
