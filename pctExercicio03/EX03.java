package pctExercicio03;

import java.util.Scanner;

public class EX03 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);

		int contador = 0;
		String texto;
		System.out.println("Digite um número");
		texto = receba.nextLine();
		
		String palavra = texto.toLowerCase();
		
		for (int i = 0; i < palavra.length(); i++) {

			char num = palavra.charAt(i);
			
			if (num == '1') {
				contador++;
			}
		}
		
		System.out.println("A quantidade de 1  em seu número escolhido é : " + contador);
	}
}