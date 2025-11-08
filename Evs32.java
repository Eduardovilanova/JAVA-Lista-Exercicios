package EduardoVilanova;

import java.util.Scanner;

public class Evs32 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs32 - Programa para criar tabuada usando do while");
		System.out.println("**********************************************************************************");

		System.out.print("Digite um número para ver sua tabuada: ");
		int num = ler.nextInt();

		int i = 1;
		do {
			System.out.println(num + " x " + i + " = " + (num * i));
			i++;
		} while (i <= 10);
	}

}
