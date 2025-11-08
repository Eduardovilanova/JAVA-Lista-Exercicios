package EduardoVilanova;

import java.util.Scanner;

public class Evs26 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs26 - Programa para descobrir se um número é primo ou não");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número: ");
		int num = ler.nextInt();

		int i = 1, divisores = 0;

		while (i <= num) {
			if (num % i == 0)
				divisores++;
			i++;
		}

		if (divisores == 2)
			System.out.println(num + " é primo!");
		else
			System.out.println(num + " não é primo.");
	}

}
