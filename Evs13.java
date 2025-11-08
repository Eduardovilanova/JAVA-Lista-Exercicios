package EduardoVilanova;

import java.util.Scanner;

public class Evs13 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs13 - Programa que faz a soma dos 100 primeiros números naturais");
		System.out.println("**********************************************************************************");

		int soma = 0;
		for (int i = 1; i <= 100; i++) {
			soma += i;
		}
		System.out.println("Soma de 1 até 100 = " + soma);
	}

}
