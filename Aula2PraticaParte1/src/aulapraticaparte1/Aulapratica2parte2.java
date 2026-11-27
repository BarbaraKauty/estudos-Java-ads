package aulapraticaparte1;

public class Aulapratica2parte2 {

	// Esta é aula pratica 2 parte 2 da disciplina de programaçao orientada a objetos (POO)
	// EXERCICIO 2: Crie uma classe aluno com atributos string, nome, curso. Crie também um atributo
	//da classe Avaliacao. Cada aluno deve ter uma Avaliacao associada. Crie uma mensagem que imprima
	//as informacoes completas desse aluno
	
	Aluno a1 = new Aluno("Mario", "Encanador", new Avaliacao(9,10,3));
	Aluno a2 = new Aluno("Luigi", "Médico", new Avaliacao(6,8,10));
	{
	a1.info();
	a2.info(); // esses aqui sao os métodos acoes que iram imprimir as informacoes
	}

}