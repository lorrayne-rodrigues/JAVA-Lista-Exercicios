package Lorrayne;

import java.util.Scanner;

public class LRP10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP10 - Ano bissexto *");
		System.out.println("****************************************");

		Scanner entrada = new Scanner(System.in);
		System.out.println("Diga o ano");
		int ano = entrada.nextInt();

		if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
			System.out.println("ano bissexto");
		else
			System.out.println("ano comum");
	}

}
