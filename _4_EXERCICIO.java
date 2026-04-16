package lista4_flowgorithm;

import java.util.Scanner;

public class _4_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int idade;

        System.out.println("Informe a idade do nadador.");
        idade = sc.nextInt();

        if (idade >= 5 & idade <= 7) {
            System.out.println("O nadador é da categoria infantil.");
        }
        if (idade >= 8 & idade <= 17) {
            System.out.println("O nadador é da categoria Juvenil.");
        }
        if (idade > 18) {
            System.out.println("O nadador é da categoria Senior.");
            sc.close();
        }
    }
}
