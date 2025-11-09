package Lorrayne;

import java.util.Scanner;

public class LRP04 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP04 - Pode votar? *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite sua idade");
		int idade = captura.nextInt();

		if (idade >= 16)
			System.out.println("Já pode votar.");

		else
			System.out.println("ainda não é permitido");
	}
}
