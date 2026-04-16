package lista4_flowgorithm;

import java.util.Scanner;

public class _6_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char operador;
        double n1, n2;
        System.out.println("Informe um caractere: (+, -, *, /)");
        operador = sc.nextLine().charAt(0);
        System.out.println("Informe o primeiro número: ");
        n1 = sc.nextDouble();
        System.out.println("Informe o segundo número: ");
        n2 = sc.nextDouble();
        if (operador == '+') {
            System.out.println("O resultado da soma é: " +(n1+n2) );}
        else if (operador == '-') {
            System.out.println("O resultado da subtração é: " +(n1-n2) );
        } else if (operador == '*') {
            System.out.println("O resultado da multiplicação é: " +(n1*n2) );
        } else if (operador == '/') {
            System.out.println("O resultado da porcentagem é: " +(n1/n2) );
        }
        sc.close();

    }
}
