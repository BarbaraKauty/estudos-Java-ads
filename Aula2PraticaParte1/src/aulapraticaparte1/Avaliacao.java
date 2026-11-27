package aulapraticaparte1;

// aqui criamos uma classe chamada Avaliacao para receber seus atributos
// ela se conecta com o exercicio 1 da aula pratica 2 parte 1

public class Avaliacao {
 
	double n1, n2, n3;
	
	Avaliacao(){
		
	}
	
	Avaliacao (double n1, double n2, double n3){
		this.n1 = n1;  // palavrinha pra marcar a diferença das variaveis marcando o atributo certo mesmo que seja igual
		this.n2 = n2;
		this.n3 = n3;
		
	}
	public double mediaAritmetica() {
		return (n1 + n2 + n3)/3;
	}
	
	
	public double mediaPonderada() {
		return (n1*2 + n2*3 + n3*4)/9;
	}
	
}
