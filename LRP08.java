
package Lorrayne;

import java.util.Scanner;

public class LRP08 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("****************************************");
		System.out.println("*Lorrayne Rodrigues Pereira - 0025665*");
		System.out.println("*  Classe LRP08 - Login simples *");
		System.out.println("****************************************");

		Scanner captura = new Scanner(System.in);

		String usuarioCorreto = "0025665";
		String senhaCorreta = "lolo";

		System.out.println("Digite o usuário");
		String usuario = captura.next();

		System.out.println("Digite a senha");
		String senha = captura.next();

		if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
			System.out.println("Login concluído com sucesso!!!");

		else
			System.out.println("Erro de login");
	}

}
