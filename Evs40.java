package EduardoVilanova;

import java.util.Scanner;

public class Evs40 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs40 - Programa que mostra o maior número digitado");
		System.out.println("**********************************************************************************");

		int num, maior = Integer.MIN_VALUE;

		do {
			System.out.print("Digite um número (negativo para sair): ");
			num = ler.nextInt();

			if (num >= 0 && num > maior)
				maior = num;
		} while (num >= 0);

		if (maior == Integer.MIN_VALUE)
			System.out.println("Nenhum número positivo foi digitado.");
		else
			System.out.println("O maior número digitado foi: " + maior);
	}

}
