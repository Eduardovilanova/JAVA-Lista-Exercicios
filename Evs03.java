package EduardoVilanova;

import java.util.Scanner;

public class Evs03 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs03 - Programa para descobrir qual o maior de dois números");
		System.out.println("**********************************************************************************");

		System.out.println("Digite o primeiro número: ");
		int a = entrada.nextInt();

		System.out.println("Digite o segundo número: ");
		int b = entrada.nextInt();

		if (a < b)
			System.out.println("O maior é : " + b);
		else if (b < a)
			System.out.println("O maior é : " + a);
		else
			System.out.println("Os dois são iguais.");

	}

}
