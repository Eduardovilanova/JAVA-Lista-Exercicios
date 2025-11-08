package EduardoVilanova;

import java.util.Scanner;

public class Evs10 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs10 - Programa para descobrir se o ano é bissexto");
		System.out.println("**********************************************************************************");
		
		System.out.print("Digite o ano: ");
        int ano = ler.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
            System.out.println("Ano bissexto!");
        else
            System.out.println("Ano comum.");
	}

}
