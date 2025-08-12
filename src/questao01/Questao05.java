package questao05;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantidade de laranjas: ");
        int qtd = sc.nextInt();
        double preco = (qtd < 12) ? 0.50 : 0.30;
        double total = qtd * preco;
        System.out.printf("Valor total: R$ %.2f%n", total);
        sc.close();
    }
}