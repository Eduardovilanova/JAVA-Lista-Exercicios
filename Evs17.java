package EduardoVilanova;

import java.util.Scanner;

public class Evs17 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs17 - Programa para descobrir o quadrado dos números de 1 a 10");
		System.out.println("**********************************************************************************");

		for (int i = 1; i <= 10; i++) {
			System.out.println(i + "² = " + (i * i));
		}
	}

}
