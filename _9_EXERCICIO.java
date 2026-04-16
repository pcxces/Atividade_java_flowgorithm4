package lista4_flowgorithm;

import java.util.Scanner;

public class _9_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char letra;

        System.out.println("Digite uma letra, e irei falar se ela é vogal ou constante");
        System.out.println("(digite em maiusculo!");
        letra = sc.nextLine().charAt(0);

        if (letra == 'A') {
            System.out.println("A letra é vogal");
        } else if (letra == 'E') {
            System.out.println("A letra é vogal");
        } else if (letra == 'I') {
            System.out.println("A letra é vogal");
        } else if (letra == 'O') {
            System.out.println("A letra é vogal");
        } else if (letra == 'U') {
            System.out.println("A letra é vogal");
        } else System.out.println("A letra é constante");
        sc.close();
    }
}
