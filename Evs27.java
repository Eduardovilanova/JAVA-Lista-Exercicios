package EduardoVilanova;

import java.util.Scanner;

public class Evs27 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs27 - Programa para contar quantos números ímpares foram digitados");
		System.out.println("**********************************************************************************");

		int contador = 1, impares = 0;

		while (contador <= 10) {
			System.out.print("Digite o " + contador + "º número: ");
			int num = ler.nextInt();
			if (num % 2 != 0)
				impares++;
			contador++;
		}

		System.out.println("Quantidade de números ímpares: " + impares);
	}

}