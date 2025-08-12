package questao18;
import java.util.Scanner;

public class Principal {
    static boolean ehPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();

        int cont = 0;
        for (int i = Math.min(a, b); i <= Math.max(a, b); i++) {
            if (ehPrimo(i)) cont++;
        }
        System.out.println("Quantidade de primos: " + cont);
        sc.close();
    }
}