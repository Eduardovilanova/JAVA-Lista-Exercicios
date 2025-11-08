package EduardoVilanova;

import java.util.Scanner;

public class Evs22 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs22 - Programa para somar números");
		System.out.println("**********************************************************************************");

		int num, soma = 0;

		System.out.println("Digite números (0 para parar):");
		num = ler.nextInt();

		while (num != 0) {
			soma += num;
			num = ler.nextInt();
		}

		System.out.println("Soma total = " + soma);
	}

}
