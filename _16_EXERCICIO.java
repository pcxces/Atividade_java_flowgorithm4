package lista4_flowgorithm;

import java.util.Scanner;

public class _16_EXERCICIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.println("Digite um numero:");
        num = sc.nextInt();

        System.out.println((num%2==0 && num%3==0 && num%5==0)? "Este numero é divisivel por 2,3 e 5" : "Este numero nao é divisivel por 2,3 e 5.");
        sc.close();


        }

    }




