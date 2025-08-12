package questao07;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Lado 1: ");
        int a = sc.nextInt();
        System.out.print("Lado 2: ");
        int b = sc.nextInt();
        System.out.print("Lado 3: ");
        int c = sc.nextInt();

        if (a < b + c && b < a + c && c < a + b) {
            if (a == b && b == c) {
                System.out.println("Equilátero");
            } else if (a == b || b == c || a == c) {
                System.out.println("Isósceles");
            } else {
                System.out.println("Escaleno");
            }
        } else {
            System.out.println("Não é um triângulo válido");
        }
        sc.close();
    }
}