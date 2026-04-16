package lista4_flowgorithm;

import java.util.Scanner;

public class _2_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, n3;

        System.out.println("Informe o primeiro número: ");
        n1 = sc.nextInt();
        System.out.println("Informe o segundo número: ");
        n2 = sc.nextInt();
        System.out.println("Informe o terceiro número: ");
        n3 = sc.nextInt();

        System.out.println((n1 + n2 > n3) ? "O número pode formar um triangulo" : "O número não pode formar um triangulo");
        sc.close();
    }
}
