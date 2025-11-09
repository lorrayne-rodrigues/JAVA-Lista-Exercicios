package Lorrayne;

import java.util.Scanner;

public class LRP39 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP39 - Validar número entre 1 e 5 *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número entre 1 e 5: ");
            numero = input.nextInt();
        } while (numero < 1 || numero > 5);

        System.out.println("Número válido digitado: " + numero);
       
    }
}
