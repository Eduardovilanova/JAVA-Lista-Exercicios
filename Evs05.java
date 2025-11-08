package EduardoVilanova;

import java.util.Scanner;

public class Evs05 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs05 - Programa para descobrir qual sua nota e se foi aprovado ou não");
		System.out.println("**********************************************************************************");

		System.out.println("Digite sua nota no primeiro bimestre: ");
		float nota1 = ler.nextFloat();

		System.out.println("Digite sua nota no segundo bimestre: ");
		float nota2 = ler.nextFloat();

		float notafinal = (nota1 + nota2) / 2;

		if (notafinal >= 6)
			System.out.println("Sua nota final foi " + notafinal + " parabéns você foi aprovado!!!");

		else if (notafinal >= 5)
			System.out.println("Sua nota final foi " + notafinal + " você ficou de recuperação.");

		else
			System.out.println("Sua nota final foi " + notafinal + " você está reprovado.");

	}

}
