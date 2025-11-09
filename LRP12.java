package Lorrayne;

import java.util.Scanner;

public class LRP12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP12 - Tabuada de um número *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);
		System.out.println("Digite um número para ver sua tabuada:");
		int numero = captura.nextInt();
		System.out.println("Tabuada de "+ numero+ ":");
		for(int i =1; i<=10; i++) {
			System.out.println(numero+ "x"+i+" = "+(numero*i));
		}
	}

}
