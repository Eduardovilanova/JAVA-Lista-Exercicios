package EduardoVilanova;

import java.util.Scanner;

public class Evs37 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs37 - Programa que soma até o número ser múltiplo de 10");
		System.out.println("**********************************************************************************");

		int num, soma = 0;

		do {
			System.out.print("Digite um número: ");
			num = ler.nextInt();
			soma += num;
		} while (num % 10 != 0);

		System.out.println("Soma total = " + soma);
	}

}
