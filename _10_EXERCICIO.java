package lista4_flowgorithm;

import java.util.Scanner;

public class _10_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hr1, hr2;

        System.out.println("Informe a hora do inicio do jogo: ");
        hr1 = sc.nextInt();
        System.out.println("Informe a hora do fim do jogo: ");
        hr2 = sc.nextInt();

        System.out.println((hr2 < hr1) ? "O jogo terminou" : "O jogo ainda continua");
        sc.close();
    }
}
