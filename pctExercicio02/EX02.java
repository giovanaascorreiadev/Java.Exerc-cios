package pctExercicio02;

import java.util.Scanner;

public class EX02 {

	public static void main(String[] args) {
	Scanner receba = new Scanner(System.in);
	
    String texto;
    System.out.println("Digite uma palavra");
    texto = receba.nextLine();
    
    String palavra;
    palavra = texto;
    
    boolean erro = false;
    
    for (int i = 0; i < palavra.length(); i++) {
    	System.out.println(palavra.charAt(i));
    	
    	char inicio = palavra.charAt(i);
    	char fim = palavra.charAt(palavra.length() - 1 - i);
    	
    	if (inicio != fim) {
    		erro = true;
    	}
    }
    
    if (erro == true) {
    	System.out.println("Não é um palíndromo");
    } else {
    	System.out.println("É um palíndromo");
    }

	}

}