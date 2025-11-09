package Lorrayne;

import java.util.Scanner;

public class LRP25 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP25 - Tabuada com while*");
		System.out.println("****************************************");

		Scanner input = new Scanner(System.in);
		System.out.print("Digite um número para ver sua tabuada: ");
		int num = input.nextInt();

		int i = 1;
		while (i <= 10) {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}

	}

}
