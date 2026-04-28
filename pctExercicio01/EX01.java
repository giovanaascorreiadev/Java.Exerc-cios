package pctExercicio01;

import java.util.Scanner;

public class EX01 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);

		int contador =0;
		String texto;
		System.out.println("Digite uma palavra");
		texto = receba.nextLine();
		System.out.println("O número de caracteres da sua palavra é: " + texto.length());
		System.out.println( "Sua palavra em letras maiúsculas é: " + texto.toUpperCase());
		String palavra =  texto.toLowerCase();

		for (int i = 0; i < palavra.length(); i++) {

			char letra = palavra.charAt(i);
			if( letra == 'a'|| letra =='e'|| letra == 'i'|| letra == 'o'|| letra == 'u') {
				contador++;			
				
			}
		
		}
		System.out.println( "O número de vogais é: " + contador);

		receba.close();
	}

}
