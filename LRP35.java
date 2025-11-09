package Lorrayne;

import java.util.Scanner;

public class LRP35 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP35 - Número positivo obrigatório *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        int numero;

        do {
            System.out.print("Digite um número positivo: ");
            numero = input.nextInt();
        } while (numero <= 0);

        System.out.println("Número positivo aceito!");
    
    }
}
