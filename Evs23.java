package EduardoVilanova;

import java.util.Scanner;

public class Evs23 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs23 - Programa para inserir a senha correta");
		System.out.println("**********************************************************************************");

		final String senhaCorreta = "1234";
		String senha = "";

		while (!senha.equals(senhaCorreta)) {
			System.out.print("Digite a senha: ");
			senha = ler.next();

			if (!senha.equals(senhaCorreta))
				System.out.println("Senha incorreta! Tente novamente.");
		}

		System.out.println("Acesso permitido!");
	}

}
