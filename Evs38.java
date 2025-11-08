package EduardoVilanova;

import java.util.Scanner;

public class Evs38 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs38 - Programa que pede pra escolher pra sair");
		System.out.println("**********************************************************************************");

		char resposta;

		do {
			System.out.print("Deseja sair? (s/n): ");
			resposta = ler.next().toLowerCase().charAt(0);
		} while (resposta != 's');

		System.out.println("Programa encerrado.");
	}

}
