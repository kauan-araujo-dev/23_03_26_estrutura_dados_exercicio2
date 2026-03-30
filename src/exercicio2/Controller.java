package exercicio2;

import br.com.fateczl.pilha.PilhaStrings;

public class Controller {
	
	public boolean comparaPalavras(String palavra) {
		
		String palavraInvertida = invertePalavra(palavra);
		
		if(palavra.equalsIgnoreCase(palavraInvertida) && !palavra.equals("")) {
			return true;
		}else {
			return false;
		}
		
		
	}
	
	public String invertePalavra(String palavra) {
		
		PilhaStrings pilha = new PilhaStrings();
		for (int i = 1; i <= palavra.length(); i++) {
			pilha.push(palavra.substring(i-1, i));
		}
		StringBuilder palavraInvertida = new StringBuilder();
		int tamanho = pilha.size();
		if(!pilha.isEmpty()) {
			for (int i = 0; i < tamanho; i++) {
				try {
					palavraInvertida.append(pilha.pop());
				} catch (Exception e) {
					System.out.println("Ocorreu um erro!");
				}
			}
		}
		return palavraInvertida.toString();
	}
}
