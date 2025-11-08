package EduardoVilanova;

import java.util.Scanner;

public class Evs33 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs33 - Programa de menu com opção de sair");
		System.out.println("**********************************************************************************");

		int opcao;

		do {
			System.out.println("\n=== MENU ===");
			System.out.println("1 - Mensagem");
			System.out.println("2 - Sair");
			System.out.print("Escolha uma opção: ");
			opcao = ler.nextInt();

			if (opcao == 1)
				System.out.println("Você escolheu a mensagem!");
			else if (opcao != 2)
				System.out.println("Opção inválida, tente novamente.");
		} while (opcao != 2);

		System.out.println("Encerrando o programa...");
	}

}
