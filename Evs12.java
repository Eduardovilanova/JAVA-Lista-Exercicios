package EduardoVilanova;

import java.util.Scanner;

public class Evs12 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs12 - Programa para criar a tabuada de um número");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número para ver a tabuada: ");
		int num = ler.nextInt();

		for (int i = 1; i <= 10; i++) {
			System.out.println(num + " x " + i + " = " + (num * i));
		}
	}

}
