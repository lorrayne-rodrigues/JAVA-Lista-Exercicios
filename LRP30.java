package Lorrayne;

import java.util.Scanner;

public class LRP30 {
	public static void main(String[] args) {

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP30 - Menu até escolher sair *");
		System.out.println("****************************************");

		Scanner input = new Scanner(System.in);
		int opcao = 0;

		while (opcao != 4) {
			System.out.println("\n******** MENU ********");
			System.out.println("1 - Dizer Olá");
			System.out.println("2 - Mostrar a data atual");
			System.out.println("3 - Mostrar um número aleatório");
			System.out.println("4 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = input.nextInt();

			if (opcao == 1) {
				System.out.println("Olá, usuário!");
			} else if (opcao == 2) {
				System.out.println("Data atual: " + java.time.LocalDate.now());
			} else if (opcao == 3) {
				System.out.println("Número aleatório: " + (int) (Math.random() * 100));
			} else if (opcao == 4) {
				System.out.println("Encerrando o programa...");
			} else {
				System.out.println("Opção inválida! Tente novamente.");
			}
		}
	}
}