package EduardoVilanova;

import java.util.Scanner;

public class Evs14 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		System.out.println("**********************************************************************************");
		System.out.println("* Aluno: Eduardo Vilanova Dos Santos - RA: 0024948");
		System.out.println("* Classe Evs14 - Programa para mostrar os números pares de 0 a 50");
		System.out.println("**********************************************************************************");
		
		System.out.println("Números pares de 0 a 50:");
        for (int i = 0; i <= 50; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");
        }
	}

}
