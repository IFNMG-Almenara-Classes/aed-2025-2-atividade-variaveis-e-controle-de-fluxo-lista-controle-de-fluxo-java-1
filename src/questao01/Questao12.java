package questao12;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pares = 0;
        int soma = 0;
        int count = 0;

        while (true) {
            System.out.print("Digite um número (0 para sair): ");
            int num = sc.nextInt();
            if (num == 0) break;
            soma += num;
            count++;
            if (num % 2 == 0) pares++;
        }

        if (count > 0) {
            double media = (double) soma / count;
            System.out.println("Quantidade de números pares: " + pares);
            System.out.printf("Média: %.2f%n", media);
        }
        sc.close();
    }
}