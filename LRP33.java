
package Lorrayne;

import java.util.Scanner;

public class LRP33 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP33 - Menu com opção sair  *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\nMenu:");
            System.out.println("1 - Mensagem");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = input.nextInt();

            if (opcao == 1) {
                System.out.println("Você escolheu a mensagem");
            } else if (opcao != 2) {
                System.out.println("Opção inválida. Tente novamente");
            }
        } while (opcao != 2);

        System.out.println("Encerrando o programa");
       
    }
}

