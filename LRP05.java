package Lorrayne;

import java.util.Scanner;

public class LRP05 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP05 - Notas e aprovações *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		System.out.println("Digite sua primeira nota");
		float n1 = captura.nextFloat();

		System.out.println("Digite sua segunda nota");
		float n2 = captura.nextFloat();

		if ((n1 + n2) / 2 >= 6.0)
			System.out.println("Você está aprovado");
		else
			System.out.println("Recuperação lhe chama");
	}
}
