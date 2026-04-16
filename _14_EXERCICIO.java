package lista4_flowgorithm;

import java.util.Scanner;

public class _14_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sal, imp;

        System.out.println("Informe o salario para calculo do imposto.");
        sal = sc.nextInt();

        if (sal < 2000) {
            System.out.println("Isento de imposto");
        } else if (sal > 2000 && sal <= 5000) {
            System.out.println("Imposto de 10% aplicado, novo salario:" + sal * 0.9);
        } else if (sal > 5000) {
            System.out.println("Imposto de 20% aplicado, novo salario:" + sal * 0.8);
        }
        sc.close();

    }


}






