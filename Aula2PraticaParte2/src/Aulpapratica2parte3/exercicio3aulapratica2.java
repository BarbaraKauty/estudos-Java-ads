package Aulpapratica2parte3;

public class exercicio3aulapratica2 {
     // parte do exercicio 3 da aula pratica 2 parte 3
	//os atributos: numero (int), titular (string), saldo (float) e limite (float)
	
	int numero;
	String titular;
	double saldo;
	double limite;
	
	
	
	public exercicio3aulapratica2(int numero, String titular, double saldo, double limite) {
		super();
		this.numero = numero;
		this.titular = titular;
		this.saldo = saldo;
		this.limite = limite;
	}

	// o boolean vai retornar verdadeiro ou salfe se o saldo for maior que oque disponivel vai dar false
	boolean sacar(double valor) {
		if(valor > limite || valor > saldo || valor <=0) {
			return false;
		}
		
		saldo -= valor;
		return true;
	}
	
	boolean deposito(double valor) {
		if(valor <= 0) {
			return false;
		}
		
		saldo += valor;
		return true;
	}
	void info() {
		System.out.println("Nome:  " + titular);
		System.out.println("Numero:  " + numero);
		System.out.println("Saldo:  " + saldo);
		System.out.println("Limite:  " + limite);
	}
	
}
