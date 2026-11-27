package projetolivro;

  //classe filha. Ou seja o projeto Livro.java é superclasse (pai) e LivroFisico.java subclasse (filha)
	public class LivroFisico extends Livro { // tudo que tem dentro de Livro.java - foi erdado por LivroFisico.java automaticamente 
		private int tiragem;
		private int peso;
		
		
		public int getTiragem() {
			return tiragem;
		}
		public void setTiragem(int tiragem) {
			this.tiragem = tiragem;
		}
		public int getPeso() {
			return peso;
		}
		public void setPeso(int peso) {
			this.peso = peso;
		
			
		}
		// criado abaixo o construtor com todos os parametros dentro dos atributos, tiragem, peso, titulo, autor e etc
		public LivroFisico(String titulo, Autor autor, String genero, int edicao, int tiragem, int peso) {
			super(titulo, autor, genero, edicao);
			this.tiragem = tiragem;
			this.peso = peso;
		}
		
		public LivroFisico() {} //construtor vazio criado apenas porque ja foi criado um na classe pai do arquivo Livro.java
		
		@Override //significa que que esse metodo esta sobescrevendo alguma coisa (anotacao) tambem mostra erros de informacoes
		public void info() {
			super.info(); //referencia da classe pai (superclasse), chamando tudo que foi feito por esse metodo
			System.out.println("Tiragem:  "+ tiragem);
			System.out.println("Peso:  "+ peso);
		}
	
	

}
