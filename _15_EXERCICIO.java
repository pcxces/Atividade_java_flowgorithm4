package lista4_flowgorithm;

import java.util.Scanner;

public class _15_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mes, dia;

        System.out.println("Informe o seu dia de nascimento:");
        dia = sc.nextInt();
        System.out.println("Informe o seu mês de nascimento:");
        mes = sc.nextInt();

        if (dia >= 21 && mes >= 3) {
            System.out.println("Ele é do signo áries");
        } else if (dia <= 19 && mes <= 4) {
            System.out.println("Você é do signo áries");
        } else System.out.println("Você não é do signo áries!");
        sc.close();
    }
}
