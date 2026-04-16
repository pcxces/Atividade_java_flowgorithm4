package lista4_flowgorithm;

import java.util.Scanner;

public class _8_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double peso, altura;

        System.out.println("Informe peso e altura para o calculo do seu IMC.");
        peso = sc.nextDouble();
        altura = sc.nextDouble();
        double result = (peso / (altura * altura));

        if (result < 18.5) {
            System.out.println("Você está abaixo do peso, seu IMC é: " +result);
        } else if (result > 18.5 & result < 25.0) {
            System.out.println("Você está no peso ideal, seu IMC é: " + result);
        } else if (result > 25.0 & result < 30.0) {
            System.out.println("Você está com sobrepeso, seu IMC é: " + result);
        } else if (result > 35 & result < 39.9) {
            System.out.println("Você está com sobrepeso  grau II, seu IMC é: " + result);
        } else if (result > 40) {
            System.out.println("Você está com sobrepeso grau III, seu IMC é: " + result);
        }
        sc.close();
    }
}
