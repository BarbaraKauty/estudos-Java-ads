package Aulpapratica2parte3;

public class aulapratica2parte3exer3 {

	public static void main(String[] args) {
		
		exercicio3aulapratica2 c1 = new exercicio3aulapratica2(111, "Mario", 2000,500);
		
		c1.info();
		if (!c1.sacar(200)) { //esse aqui é uma condicao pra no caso do cliente nao conseguir sacar 
			System.out.println("Problema ao tentar sacar.");
		}
		c1.deposito(500);
		System.out.println(); // isso aqui é so pra fazer uma quebra de linha pra nao imprimir tudo muito colado
		c1.info();
		
	}

}


//AULA PRATICA 2 - PARTE 3 - EXERCICIO 3 
		//crie uma classe Conta para administrar contas correntes de um banco
		// int numero, string titular, float saldo, float limite
		//crie os métodos bool sacar (float) - bool deposita (float) - void info()