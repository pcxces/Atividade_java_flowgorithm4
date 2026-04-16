package lista4_flowgorithm;

import java.util.Scanner;

public class _12_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double pay;
        int forma;

        System.out.println("Informe o valor do produto: ");
        pay = sc.nextDouble();
        System.out.println("Forma de pagamento");
        System.out.println("(1. À vista com 10% desc.)");
        System.out.println("(2. Cartão com 5% desc.)");
        System.out.println("(3. 2x  preço normal)");
        forma = sc.nextInt();

        if (forma == 1) {
            System.out.println("Desconto de 10% aplicado com sucesso, na compra de: " + (pay * 0.9));
        } else if (forma == 2) {
            System.out.println("Desconto de 5% aplicado com sucesso, novo valor: " + (pay * 0.95));
        } else if (forma == 3) {
            System.out.println("Compra dividida de 2x, primeira parcela: " +(pay/2));
        }
        else System.out.println("Forma de pagamento invalida");
        sc.close();
    }
}
