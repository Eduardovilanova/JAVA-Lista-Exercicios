package EduardoVilanova;

import java.util.Scanner;

public class Evs01 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs01 - Programa para descobrir se um número é positivo ou negativo");
		System.out.println("**********************************************************************************");

		System.out.println("Digite um número: ");
		int num = entrada.nextInt();

		if (num < 0)
			System.out.println("Número negativo.");

		else if (num > 0)
			System.out.println("Número positivo.");

		else
			System.out.println("Número igual a zero.");

	}

}
