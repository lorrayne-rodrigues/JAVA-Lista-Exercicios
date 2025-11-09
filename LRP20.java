package Lorrayne;

import java.util.Scanner;

public class LRP20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP20 - Números de Fibonacci  *");
		System.out.println("****************************************");

		Scanner input = new Scanner(System.in);
		System.out.print("Quantos termos da sequência de Fibonacci você quer? ");
		int n = input.nextInt();

		int a = 0, b = 1;

		System.out.println("Sequência de Fibonacci (" + n + " termos):");
		for (int i = 1; i <= n; i++) {
			System.out.print(a + " ");
			int proximo = a + b;
			a = b;
			b = proximo;
		}
	}
}
