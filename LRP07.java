package Lorrayne;

import java.util.Scanner;

public class LRP07 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP07 - Triângulo válido *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);
		System.out.println("Lado a");
		int a = captura.nextInt();

		System.out.println("Lado b");
		int b = captura.nextInt();

		System.out.println("Lado c");
		int c = captura.nextInt();

		if (a + b > c && b + c > a && a + c > b)
			System.out.println("É válido");
		else
			System.out.println("Nâo é válido");

	}
}
