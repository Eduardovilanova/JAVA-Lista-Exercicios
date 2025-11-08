package EduardoVilanova;

import java.util.Scanner;

public class Evs28 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs28 - Programa para somar todos os números pares de 1 a 100");
		System.out.println("**********************************************************************************");

		int i = 1, soma = 0;

		while (i <= 100) {
			if (i % 2 == 0)
				soma += i;
			i++;
		}

		System.out.println("Soma dos pares de 1 a 100 = " + soma);
	}

}
