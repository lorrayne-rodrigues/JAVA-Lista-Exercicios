package Lorrayne;

import java.util.Scanner;

public class LRP40 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP40 - Maior número até negativo *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        int num;
        int maior = Integer.MIN_VALUE;

        do {
            System.out.print("Digite um número (negativo para sair): ");
            num = input.nextInt();

            if (num >= 0 && num > maior) {
                maior = num;
            }
        } while (num >= 0);

        if (maior == Integer.MIN_VALUE) {
            System.out.println("Nenhum número positivo foi digitado.");
        } else {
            System.out.println("O maior número digitado foi: " + maior);
        }

     
    }
}
