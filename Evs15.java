package EduardoVilanova;

import java.util.Scanner;

public class Evs15 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs15 - Programa para descobrir o fatorial de um número");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número: ");
		int n = ler.nextInt();

		long fatorial = 1;
		for (int i = 1; i <= n; i++) {
			fatorial *= i;
		}

		System.out.println("Fatorial de " + n + " = " + fatorial);
	}

}
