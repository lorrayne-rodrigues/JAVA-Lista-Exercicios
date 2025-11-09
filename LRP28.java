package Lorrayne;

public class LRP28 {

	public static void main(String[] args) {
		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LR28 - Soma dos pares ate 100 *");
		System.out.println("****************************************");

		// TODO Auto-generated method stub
		int i = 1;
		int soma = 0;

		while (i <= 100) {
			if (i % 2 == 0) {
				soma += i;
			}
			i++;
		}

		System.out.println("Soma dos números pares de 1 a 100: " + soma);

	}

}
