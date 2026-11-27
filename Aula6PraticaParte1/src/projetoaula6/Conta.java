package projetoaula6;

public class Conta {
     String nome;
     double saldo;
     
     
     
	 public Conta(String nome, double saldo) {
		super();
		this.nome = nome;
		this.saldo = saldo;
	 }
	 
	 void depositar(int valor) {
		 if(valor <0) {
		 throw new RuntimeException("Valor Inválido");
		 }
		 saldo += valor;
		 
		
	 }
     
     void sacar(int valor) {
    	 
    	 if(valor> saldo) {
    		 throw new RuntimeException("Saldo Insuficiente");
    	 }
    	 
    	 if(valor <0) {
    		 throw new RuntimeException("Valor Inválido");
    	 }
    	 saldo -= valor;
     }
     
     void info() {
    	 System.out.println("-------------");
    	 System.out.println("Nome:  "+ nome);
    	 System.out.println("Saldo: "+saldo);
     }
         
}
