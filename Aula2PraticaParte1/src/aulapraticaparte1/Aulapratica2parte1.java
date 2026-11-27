package aulapraticaparte1;

public class Aulapratica2parte1 {

	
	// Esta é aula pratica 2 parte 1 da disciplina de programaçao orientada a objetos (POO)
	//EXERCICIO 1 - Crie uma classe Avaliação, com três atributos reais chamados nota1, nota2, nota3, e crie
	//dois métodos para calcular e retornar diferentes tipos de média
	// média aritmética e média ponderada (pesos 2,3 e 4)
	
	public static void main(String[] args) {
		
		Avaliacao luigi = new Avaliacao();
		luigi.n1=8;
		luigi.n2=6;
		luigi.n3=9;
		
		Avaliacao mario = new Avaliacao(7,4,10);
		
		
		System.out.println("Media Aritmetica do Mario:  " + mario.mediaAritmetica());
		System.out.println("Media Ponderada do Mario:  " + mario.mediaPonderada());
		
		System.out.println("Media Aritmetica do Luigi:  " + luigi.mediaAritmetica());
		System.out.println("Media Ponderada do Luigi:  " + luigi.mediaPonderada());
	}
	

}
