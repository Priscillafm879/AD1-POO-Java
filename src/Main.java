import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Olá, mundo!");
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número:");
        var valor1 = scanner.nextFloat();
        System.out.println("Digite o segundo número:");
        var valor2 = scanner.nextFloat();
        System.out.printf("%s + %s = %s\n", valor1, valor2, valor1 + valor2);
        scanner.close();
    }
}
