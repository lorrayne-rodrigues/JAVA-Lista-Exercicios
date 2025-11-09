package Lorrayne;

import java.util.Scanner;

public class LRP24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP24 - Verificar se um número é positivo*");
		System.out.println("****************************************");

		 Scanner input = new Scanner(System.in);
	        int numero;

	        do {
	            System.out.print("Digite um número: ");
	            numero = input.nextInt();
	        } while (numero <= 0);

	        System.out.println("Você digitou um número positivo!");
	        
	}
}