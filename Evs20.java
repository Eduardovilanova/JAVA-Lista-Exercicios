package EduardoVilanova;

import java.util.Scanner;

public class Evs20 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs20 - Programa para mostrar quantos números da sequência você quiser ver");
		System.out.println("**********************************************************************************");

		System.out.print("Quantos termos da sequência de Fibonacci você quer ver? ");
		int n = ler.nextInt();

		int a = 0, b = 1;
		System.out.print("Sequência de Fibonacci: ");

		for (int i = 1; i <= n; i++) {
			System.out.print(a + " ");
			int proximo = a + b;
			a = b;
			b = proximo;
		}
	}

}
