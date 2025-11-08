package EduardoVilanova;

import java.util.Scanner;

public class Evs07 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs07 - Programa para descobrir se um triângulo é válido");
		System.out.println("**********************************************************************************");

		System.out.print("Lado A: ");
		int a = ler.nextInt();
		System.out.print("Lado B: ");
		int b = ler.nextInt();
		System.out.print("Lado C: ");
		int c = ler.nextInt();

		if (a + b > c && a + c > b && b + c > a)
			System.out.println("Triângulo válido!");
		else
			System.out.println("Não forma um triângulo.");
	}

}
