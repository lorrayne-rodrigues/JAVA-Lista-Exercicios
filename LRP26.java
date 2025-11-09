package Lorrayne;

import java.util.Scanner;

public class LRP26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP26 - Número primo com while *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);
		 System.out.print("Digite um número: ");
	        int num = captura.nextInt();

	        int i = 1, divisores = 0;
	        while (i <= num) {
	            if (num % i == 0) {
	                divisores++;
	            }
	            i++;
	        }

	        if (divisores == 2) {
	            System.out.println(num + " é primo.");
	        } else {
	            System.out.println(num + " não é primo.");
	        }

	}

}
