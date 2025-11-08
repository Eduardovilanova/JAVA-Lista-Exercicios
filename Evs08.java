package EduardoVilanova;

import java.util.Scanner;

public class Evs08 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs08 - Esse programa é um login simples");
		System.out.println("**********************************************************************************");

		String usuarioCorreto = "admin";
		String senhaCorreta = "1234";

		System.out.print("Usuário: ");
		String usuario = ler.next();
		System.out.print("Senha: ");
		String senha = ler.next();

		if (usuario.equals(usuarioCorreto) && senha.equals(senhaCorreta))
			System.out.println("Login bem-sucedido!");
		else
			System.out.println("Usuário ou senha incorretos.");
	}

}
