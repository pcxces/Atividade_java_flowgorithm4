package lista4_flowgorithm;

import java.util.Scanner;

public class _13_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um numero de 4 digitos");
        int num = sc.nextInt();
        int parte1 = num/100;
        int parte2 = num%100;
        int soma = parte1+parte2;
        int quadrado =soma*soma;
        if (quadrado == num){
            System.out.println("Este numero é um numero magico.");}
        else {
            System.out.println("Este numero nao é um numero magico.");
            sc.close();
        }





    }
}
