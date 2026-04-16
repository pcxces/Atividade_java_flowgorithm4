package lista4_flowgorithm;

import java.util.Scanner;

public class _1_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1, n2, n3;
        System.out.println("Informe 3 numeros, um de cada vez, direi qual é o maior: ");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();

        System.out.println((n1 > n2 && n1 > n3) ? "O maior numero é o: " + n1 : (n2 > n1 && n2 > n3) ? "O maior numero é o: " + n2 : "O maior numero é o: " + n3);
        sc.close();


    }
}
