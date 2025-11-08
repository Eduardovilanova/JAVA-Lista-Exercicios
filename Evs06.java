package EduardoVilanova;

import java.util.Scanner;

public class Evs06 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs06 - Programa para descobrir se um número é multiplo de 3 ou de 5");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número: ");
		int num = ler.nextInt();

		if (num % 3 == 0 && num % 5 == 0)
			System.out.println("Múltiplo de 3 e 5.");
		else if (num % 3 == 0)
			System.out.println("Múltiplo de 3.");
		else if (num % 5 == 0)
			System.out.println("Múltiplo de 5.");
		else
			System.out.println("Não é múltiplo de 3 nem de 5.");
	}

}
