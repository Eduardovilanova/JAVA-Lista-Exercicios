package EduardoVilanova;

import java.util.Scanner;

public class Evs24 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs24 - Programa para verificar se um número é positivo");
		System.out.println("**********************************************************************************");

		int num;

		do {
			System.out.print("Digite um número: ");
			num = ler.nextInt();
		} while (num <= 0);

		System.out.println("Você digitou um número positivo!");
	}

}
