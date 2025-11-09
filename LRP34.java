package Lorrayne;

import java.util.Scanner;

public class LRP34 {
    public static void main(String[] args) {
        System.out.println("****************************************");
        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
        System.out.println("*  Classe LRP34 - Pedir senha até acertar *");
        System.out.println("****************************************");

        Scanner input = new Scanner(System.in);
        String senha;

        do {
            System.out.print("Digite a senha: ");
            senha = input.nextLine();
        } while (!senha.equals("Lorrayne"));

        System.out.println("Acesso liberado!");
       
    }
}
