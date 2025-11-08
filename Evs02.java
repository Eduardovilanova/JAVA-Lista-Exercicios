package EduardoVilanova;

import java.util.Scanner;

public class Evs02 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs02 - Programa para descobrir se um número é Ímpar ou Par");
		System.out.println("**********************************************************************************");

		System.out.println("Digite um número: ");
		int num = entrada.nextInt();

		if (num % 2 == 0)
			System.out.println("Número Par.");
		else
			System.out.println("Número Ímpar.");

	}

}
