package pctExercicio04;

import java.util.Scanner;

public class EX04 {

	public static void main(String[] args) {
		
		Scanner receba = new Scanner(System.in);

		String texto;
		System.out.println("Digite uma palavra");
		texto = receba.nextLine();

		String palavra = texto;

		for (int i = palavra.length() - 1; i >= 0; i--) {
			System.out.print(palavra.charAt(i));
		}
	}
}
	
	
	
	
	


