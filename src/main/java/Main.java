import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double numero;

        System.out.print("Digite um número: ");
        numero = sc.nextDouble();

        if (numero > 10) {
            double metade = numero / 2;
            System.out.println("A metade do número é: " + metade);
        } else {
            System.out.println("O número não é maior que 10.");
        }

        sc.close();
    }
}