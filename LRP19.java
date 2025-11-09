package Lorrayne;

import java.util.Scanner;

public class LRP19 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP19 - Verificar se um número é primo *");
		System.out.println("****************************************");

		Scanner input = new Scanner(System.in);
		System.out.print("Digite um número: ");
		int num = input.nextInt();
		int divisores = 0;

		for (int i = 1; i <= num; i++) {
			if (num % i == 0) {
				divisores++;
			}
		}

		if (divisores == 2) {
			System.out.println(num + " é primo.");
		} else {
			System.out.println(num + " não é primo.");
		}
	}

}
