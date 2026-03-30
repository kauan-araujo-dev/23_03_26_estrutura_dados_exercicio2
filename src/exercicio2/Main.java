package exercicio2;

import java.util.Scanner;

import br.com.fateczl.pilha.PilhaStrings;

public class Main {
	
	public static void main(String[] args) {
		
		PilhaStrings pilha = new PilhaStrings();
		
		Controller control = new Controller();
		
		System.out.println("Digite uma palavra: ");
		
		Scanner scanner = new Scanner(System.in);
		String palavra =  scanner.nextLine();
		
		boolean isPalindromo = control.comparaPalavras(palavra);
		
		if(isPalindromo) {
			System.out.println("A palavra " + palavra + " é um palíndromo");
		}else {
			System.out.println("A palavra " + palavra + " não é um palíndromo");
		}
	}
	
}
