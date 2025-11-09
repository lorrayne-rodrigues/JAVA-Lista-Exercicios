package Lorrayne;

import java.util.Scanner;

public final class LRP15 {

	public static void main(String[] args) {
		
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP15 - Fatorial de um número *");
		System.out.println("****************************************");

		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int n = input.nextInt();
		int fatorial = 1;

		for (int i = 1; i <= n; i++) {
			fatorial *= i;
		}

		System.out.println("Fatorial de " + n + " é: " + fatorial);

	}

}
