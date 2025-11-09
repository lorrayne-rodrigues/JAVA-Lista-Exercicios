package Lorrayne;

import java.util.Scanner;

public class LRP02 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP02 - Par ou ímpar *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite um número ");
		int n1 = captura.nextInt();

		if (n1 % 2 == 0)
			System.out.println("o número é par");
		else
			System.out.println("o número é ímpar");
	}
}
