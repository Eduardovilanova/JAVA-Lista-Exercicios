package EduardoVilanova;

import java.util.Scanner;

public class Evs29 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs29 - Programa para contar os dígitos de um número");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número positivo: ");
		int num = ler.nextInt();

		int contador = 0;
		while (num > 0) {
			num /= 10;
			contador++;
		}

		System.out.println("O número tem " + contador + " dígitos.");
	}

}
