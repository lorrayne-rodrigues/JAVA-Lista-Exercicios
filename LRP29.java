package Lorrayne;

import java.util.Scanner;

public class LRP29 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP29 - Contar dígitos de um número *");
		System.out.println("****************************************");
	
		 Scanner input = new Scanner(System.in);
	        System.out.print("Digite um número positivo: ");
	        int num = input.nextInt();

	        int contador = 0;
	        while (num > 0) {
	            num /= 10;
	            contador++;
	        }

	        System.out.println("O número tem " + contador + " dígitos.");
	}

}
