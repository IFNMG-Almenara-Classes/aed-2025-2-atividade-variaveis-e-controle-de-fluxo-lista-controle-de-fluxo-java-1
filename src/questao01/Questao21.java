package questao21;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Idade: ");
        int idade = sc.nextInt();
        System.out.print("Tempo de serviço: ");
        int tempo = sc.nextInt();

        if (idade >= 65 || tempo >= 30 || (idade >= 60 && tempo >= 25)) {
            System.out.println("Pode se aposentar");
        } else {
            System.out.println("Não pode se aposentar");
        }
        sc.close();
    }
}