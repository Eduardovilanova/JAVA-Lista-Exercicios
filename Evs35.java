package EduardoVilanova;

import java.util.Scanner;

public class Evs35 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs35 - Programa que exige um número positivo");
		System.out.println("**********************************************************************************");

		int num;

		do {
			System.out.print("Digite um número positivo: ");
			num = ler1.nextInt();
		} while (num <= 0);

		System.out.println("Número aceito: " + num);
	}

}
