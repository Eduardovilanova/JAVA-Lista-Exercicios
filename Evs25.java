package EduardoVilanova;

import java.util.Scanner;

public class Evs25 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs25 - Programa para criar uma tabuada com while");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número: ");
		int num = ler.nextInt();

		int i = 1;
		while (i <= 10) {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		}
	}

}
