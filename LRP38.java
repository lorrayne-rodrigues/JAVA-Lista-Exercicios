package Lorrayne;

import java.util.Scanner;

public class LRP38 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP38 - Confirmar saída com s *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        String resposta;

        do {
            System.out.println("Deseja sair? (s/n)");
            resposta = input.nextLine();
        } while (!resposta.equalsIgnoreCase("s"));

        System.out.println("Programa encerrado!");
       
    }
}
