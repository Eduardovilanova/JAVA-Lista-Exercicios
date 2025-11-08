package EduardoVilanova;

import java.util.Scanner;

public class Evs36 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs36 - Programa de contagem regressiva de 10 até 11");
		System.out.println("**********************************************************************************");

		int i = 10;

		do {
			System.out.println(i);
			i--;
		} while (i >= 1);
	}

}
