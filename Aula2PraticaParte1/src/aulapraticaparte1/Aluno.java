package aulapraticaparte1;


// isso aqui faz parte do exercicio 2 da aula pratica 2 parte 2
// criamos a classe aluno 


public class Aluno {
	String nome;
	String curso;
	Avaliacao notas;

	// Aqui abaixo criamos nosso construtor 
	public Aluno(String nome, String curso, Avaliacao notas) {
		super();
		this.nome = nome;
		this.curso = curso;
		this.notas = notas;
	}
	
	void info() {
		System.out.println("Nome: " + nome);
		System.out.println("Curso: " + curso);
		System.out.println("Media A: " + notas.mediaAritmetica());
		System.out.println("Media P: " + notas.mediaPonderada());
	}

}
