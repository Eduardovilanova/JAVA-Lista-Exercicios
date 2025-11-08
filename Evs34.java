package EduardoVilanova;

import java.util.Scanner;

public class Evs34 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs34 - Programa que pede a senha até acertar");
		System.out.println("**********************************************************************************");

		String senha;

		do {
			System.out.print("Digite a senha: ");
			senha = ler.next();
		} while (!senha.equals("1111"));

		System.out.println("Acesso liberado!");
	}

}
