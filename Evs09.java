package EduardoVilanova;

import java.util.Scanner;

public class Evs09 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs09 - Programa para descobrir qual a ordem crescente de 3 números");
		System.out.println("**********************************************************************************");

		int a, b, c, temp;

		System.out.print("Digite o primeiro número: ");
		a = ler.nextInt();
		System.out.print("Digite o segundo número: ");
		b = ler.nextInt();
		System.out.print("Digite o terceiro número: ");
		c = ler.nextInt();

		if (a > b) {
			temp = a;
			a = b;
			b = temp;
		}
		if (a > c) {
			temp = a;
			a = c;
			c = temp;
		}
		if (b > c) {
			temp = b;
			b = c;
			c = temp;
		}

		System.out.println("Ordem crescente: " + a + ", " + b + ", " + c);
	}

}
