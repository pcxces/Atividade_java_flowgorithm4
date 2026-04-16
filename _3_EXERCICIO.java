package lista4_flowgorithm;

import java.util.Scanner;

public class _3_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, n3;
        System.out.println("Informe 3 numeros e direi se eles podem formar um triangulo e qual tipo de triangulo são.");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();

        System.out.println((n1 + n2 > n3) ? "O número pode formar um triangulo" : "O número não pode formar um triangulo");

        if (n1 != n2 & n1 != n3 & n2 != n3) {
            System.out.println("O traingulo formado é Escaleno.");
        } else if (n1 == n2 & n1 == n3 & n2 == n3) {
            System.out.println("O triangulo formado é Equilátero");
        } if (n1 == n2 & n1 != n3) {
            System.out.println("O triangulo formado é Isósceles");
            sc.close();
        }
    }
}
