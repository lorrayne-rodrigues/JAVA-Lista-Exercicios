package Lorrayne;

import java.util.Arrays;
import java.util.Scanner;

public class LRP09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP09 - Ordem crescente*");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);
		int[] numeros = new int[3];
		for (int i = 0; i < 3; i++) {
			System.out.print("Digite o número " + (i + 1) + ": ");
			numeros[i] = captura.nextInt();
		}

		Arrays.sort(numeros);
		System.out.println("Ordem crescente: " + numeros[0] + ", " + numeros[1] + ", " + numeros[2]);

	}

}
