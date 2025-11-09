package Lorrayne;

import java.util.Scanner;

public class LRP01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP01 - Número positivo ou negativo*");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite um número ");
		int n1 = captura.nextInt();

		if (n1 > 0) {
			System.out.println("o número é positivo.");

		} else if (n1 < 0) {
			System.out.println("o número é negativo.");

		} else {
			System.out.println("o número é zero.");
		}

	}

}
