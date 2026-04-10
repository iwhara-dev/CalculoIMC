import java.util.Scanner;
import java.util.Locale;

public class CalculoIMC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        double peso, altura, imc;

        // Título
        System.out.println("=== CALCULADORA DE IMC ===");

        // Entrada de dados
        System.out.print("Digite sua altura (m): ");
        altura = sc.nextDouble();

        System.out.print("Digite seu peso (kg): ");
        peso = sc.nextDouble();

        // Cálculo
        imc = peso / (altura * altura);

        // Resultado formatado com ponto
        System.out.printf(Locale.US, "\nSeu IMC é: %.2f\n", imc);

        // Classificação
        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc < 25) {
            System.out.println("Classificação: Peso normal");
        } else if (imc < 30) {
            System.out.println("Classificação: Sobrepeso");
        } else if (imc < 35) {
            System.out.println("Classificação: Obesidade grau I");
        } else if (imc < 40) {
            System.out.println("Classificação: Obesidade grau II");
        } else {
            System.out.println("Classificação: Obesidade grau III");
        }

        // Rodapé
        System.out.println("==========================");

        sc.close();
    }
}