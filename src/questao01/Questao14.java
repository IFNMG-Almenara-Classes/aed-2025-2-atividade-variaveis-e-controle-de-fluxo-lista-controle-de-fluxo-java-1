package questao14;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valor = sc.nextDouble();
        System.out.print("Tipo de cliente (1-Comum, 2-VIP, 3-Funcionário): ");
        int tipo = sc.nextInt();

        double desconto = 0;
        if (tipo == 2) desconto = 0.05;
        else if (tipo == 3) desconto = 0.10;

        double total = valor - (valor * desconto);
        System.out.printf("Total a pagar: R$ %.2f%n", total);
        sc.close();
    }
}