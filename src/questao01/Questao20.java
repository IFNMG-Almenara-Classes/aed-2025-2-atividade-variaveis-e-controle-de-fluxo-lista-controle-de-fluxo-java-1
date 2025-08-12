package questao20;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();

        if ((n % 3 == 0) ^ (n % 5 == 0)) {
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }
        sc.close();
    }
}