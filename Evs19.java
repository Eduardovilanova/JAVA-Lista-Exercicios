package EduardoVilanova;

import java.util.Scanner;

public class Evs19 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs19 - Programa para verificar se um número é primo ou não");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número: ");
		int num = ler.nextInt();
		int divisores = 0;

		for (int i = 1; i <= num; i++) {
			if (num % i == 0)
				divisores++;
		}

		if (divisores == 2)
			System.out.println(num + " é primo!");
		else
			System.out.println(num + " não é primo.");
	}

}
