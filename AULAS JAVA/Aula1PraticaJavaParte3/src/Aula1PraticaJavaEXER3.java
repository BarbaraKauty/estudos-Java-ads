import java.util.ArrayList;
import java.util.Scanner;

public class Aula1PraticaJavaEXER3 {

	public static void main(String[] args) {
	
		//Aula pratica 1 de java parte 3 - exercicio 3
		//Leia uma sequencia de N strings e as imprima em ordem reversa. Utilize um método
		
		
		int [] megaSena = {10,20,30,40,50,60};
		//array - o array é limitado, nao tem como editar um array, é preciso fazer outro array manualmente
		//porém, existo uma classe chamada ArrayList que tras essa facilidade, de adicionar, remover, comparar, ela faz.
		//abaixo como usar:
		// esse sinal <> se chama operador diamante e dentro dele colocamos o tipo de dado que iremos trabalhar <String> para textos. 
		// dentro desse operador diamante nós temos que colocar sempre uma classe
		
		Scanner teclado = new Scanner(System.in);
		
		ArrayList<String> ListaNomes = new ArrayList<String> ();  //para isso aqui funcionar devemos importar
		System.out.println("Digite a quantidade de nomes: ");
		int qtd = teclado.nextInt();
		String nome;
		
		for(int i=0; i < qtd ; i++) {
			nome = teclado.next();
			ListaNomes.add(nome);
			
		}
		
		
	    for(int i=ListaNomes.size()-1; i>=0; i -- ) {
	    	System.out.println(ListaNomes.get(i));
	    }
	   

	}

}
