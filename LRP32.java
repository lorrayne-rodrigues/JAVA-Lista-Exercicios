
	package Lorrayne;

	import java.util.Scanner;

	public class LRP32 {
	    public static void main(String[] args) {
	        System.out.println("****************************************");
	        System.out.println("* Lorrayne Rodrigues Pereira - 0025665 *");
	        System.out.println("*  Classe LRP32 - Tabuada de um número *");
	        System.out.println("****************************************");

	        Scanner input = new Scanner(System.in);
	        System.out.print("Digite um número para ver sua tabuada: ");
	        int num = input.nextInt();

	        int i = 1;
	        do {
	            System.out.println(num + " x " + i + " = " + (num * i));
	            i++;
	        } while (i <= 10);

	       
	    }
	}


