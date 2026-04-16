package lista4_flowgorithm;

import java.util.Scanner;

public class _7_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double num;

        System.out.println("Informe um numero:");
        num = sc.nextDouble();

        if (num % 7 == 0 && num % 11 == 0) {
            System.out.println("Este numero é divisivel por 7 e por 11.");
        } else if (num % 7 == 0 && num % 11 != 0) {
            System.out.println("Este numero é divisivel apenas por 7.");
        } else if (num % 7 != 0 && num % 11 == 0) {
            System.out.println("Este numero é divisivel apenas por 11");
        } else if (num % 7 != 0 && num % 11 != 0) {
            System.out.println("Este numero nao é divisivel nem por 7 e nem por 11.");
        }
        {

        }


    }
}
