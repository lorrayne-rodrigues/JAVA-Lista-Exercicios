package Lorrayne;

import java.util.Scanner;

public class LRP06 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP06 - Múltiplo de 3 e/ou 5 *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite um número");
		int n1 = captura.nextInt();

		if (n1 % 3 == 0 && n1 % 5 == 0)
			System.out.println("Multiplo de 3 e 5");

		else if (n1 % 3 == 0)
			System.out.println("Múltiplo de 3");

		else if (n1 % 5 == 0)
			System.out.println("Múltiplo de 5");

		else
			System.out.println("não é multiplo de 3 e nem de 5");
	}
}