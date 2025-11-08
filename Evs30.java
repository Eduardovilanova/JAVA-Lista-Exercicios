package EduardoVilanova;

import java.util.Scanner;

public class Evs30 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs29 - Programa de menu ate escolher sair");
		System.out.println("**********************************************************************************");

		int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Dizer olá");
            System.out.println("2 - Mostrar data atual");
            System.out.println("3 - Mostrar uma mensagem");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = ler.nextInt();

            if (opcao == 1)
                System.out.println("Olá!");
            else if (opcao == 2)
                System.out.println("Hoje é um ótimo dia para programar!");
            else if (opcao == 3)
                System.out.println("Você está indo muito bem em Java!");
            else if (opcao == 4)
                System.out.println("Saindo... Até logo!");
            else
                System.out.println("Opção inválida, tente novamente.");
		}
	}

}
