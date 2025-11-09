package Lorrayne;

import java.util.Scanner;

public class LRP03 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP03 - Maior de dois números *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("digite o primeiro número");
		int n1 = captura.nextInt();

		System.out.println("digite o segundo número");
		int n2 = captura.nextInt();

		if (n1 > n2)
			System.out.println("O primeiro número é maior");

		else if (n1 < n2)
			System.out.println("o segundo número é maior");
		else
			System.out.println("são iguais");

	}
}
