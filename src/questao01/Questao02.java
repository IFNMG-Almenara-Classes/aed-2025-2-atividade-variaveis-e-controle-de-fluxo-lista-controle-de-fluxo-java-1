package questao02;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu peso: ");
        double peso = sc.nextDouble();
        System.out.print("Digite sua altura: ");
        double altura = sc.nextDouble();
        double imc = peso / (altura * altura);

        String classificacao;
        if (imc < 18.5) classificacao = "Magreza";
        else if (imc < 25) classificacao = "Saudável";
        else if (imc < 30) classificacao = "Sobrepeso";
        else if (imc < 35) classificacao = "Obesidade Grau I";
        else if (imc < 40) classificacao = "Obesidade Grau II (Severa)";
        else classificacao = "Obesidade Grau III (mórbida)";

        System.out.printf("Seu IMC é %.2f e você está %s%n", imc, classificacao);
        sc.close();
    }
}