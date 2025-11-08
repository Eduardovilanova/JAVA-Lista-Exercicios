package EduardoVilanova;

import java.util.Scanner;

public class Evs39 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs39 - Programa para digitar um número válido entre 1 a 5");
		System.out.println("**********************************************************************************");

		int num;

		do {
			System.out.print("Digite um número entre 1 e 5: ");
			num = ler.nextInt();
		} while (num < 1 || num > 5);

		System.out.println("Número válido: " + num);
	}

}
