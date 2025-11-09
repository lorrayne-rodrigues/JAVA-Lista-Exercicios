package Lorrayne;

import java.util.Scanner;

public class LRP37 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP37 - Soma até múltiplo de 10 *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        int num;
        int soma = 0;

        do {
            System.out.print("Digite um número: ");
            num = input.nextInt();

            if (num % 10 != 0) {
                soma += num; 
            }

        } while (num % 10 != 0);

        System.out.println("Soma total dos números digitados: " + soma);
      
    }
}
