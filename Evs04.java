package EduardoVilanova;

import java.util.Scanner;

public class Evs04 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs04 - Programa para descobrir se você pode votar ou não");
		System.out.println("**********************************************************************************");

		System.out.println("Digite sua idade: ");
		int idade = entrada.nextInt();

		if (idade >= 16)
			System.out.println("Você pode votar!!!");
		else
			System.out.println("Você não pode votar.");

	}

}
