package lista4_flowgorithm;

import java.util.Scanner;

public class _11_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Informe um número e irei falar se ele é impar ou par e se é maior ou menor que 100.");
        num = sc.nextInt();

        if (num % 2 == 0 && num > 100) {
            System.out.println("O numero é maior que 100 e é par");
        } else if (num % 2 == 0 && num < 100) {
            System.out.println("O numero é menor que 100 e é par");
        } else if (num % 2 != 0 && num > 100) {
            System.out.println("O numero é maior que 100 e é impar");
        } else if (num % 2 != 0 && num < 100) {
            System.out.println("O numero é o menor que 100 e é impar");
            sc.close();
        }

    }


}







