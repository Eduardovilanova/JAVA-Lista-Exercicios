package EduardoVilanova;

import java.util.Scanner;

public class Evs18 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs18 - Programa para descobrir os múltiplos entre 1 a 30");
		System.out.println("**********************************************************************************");

		System.out.println("Múltiplos de 3 de 1 a 30:");
		for (int i = 1; i <= 30; i++) {
			if (i % 3 == 0)
				System.out.print(i + " ");
		}
	}

}
