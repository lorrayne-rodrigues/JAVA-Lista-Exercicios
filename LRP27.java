package Lorrayne;

import java.util.Scanner;

public class LRP27 {
	 public static void main(String[] args) {
		 System.out.println("****************************************");
			System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
			System.out.println("*  Classe LRP27- Par ou ímpar *");
			System.out.println("****************************************");
	        Scanner input = new Scanner(System.in);
	        int contador = 1;
	        int impares = 0;

	        while (contador <= 10) {
	            System.out.print("Digite o " + contador + "º número: ");
	            int num = input.nextInt();

	            if (num % 2 != 0) {
	                impares++;
	            }
	            contador++;
	        }
	        System.out.println("Quantade de numeros impares" + impares);
}
}