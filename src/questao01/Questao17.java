package questao17;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        long fatorial = 1;
        for (int i = n; i >= 1; i--) {
            fatorial *= i;
        }
        System.out.println(n + "! = " + fatorial);
        sc.close();
    }
}