package lista4_flowgorithm;

import java.util.Scanner;

public class _5_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int intervalo;

        System.out.println("Informe um número entre 100 - 200: ");
        intervalo = sc.nextInt();

        System.out.println((intervalo >= 100 & intervalo <= 200) ? "Número entre o intervalo" : (intervalo > 200) ? "Intervalo acima do normal" : "Intervalo abaixo do ideal");
        sc.close();
    }
}
