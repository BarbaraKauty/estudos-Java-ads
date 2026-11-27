package projetolivro;

public abstract class Livro { // criado a classe livro 
	  protected String titulo;
      protected Autor autor;  // com A maiusculo é nome da classe, com a minusculo é o nome do objeto
      protected String genero;
      protected int edicao;
      
      
	  public String getTitulo() {
		  return titulo;
	  }
	  public void setTitulo(String titulo) {
		  this.titulo = titulo;
	  }
	  public Autor getAutor() {
		  return autor;
	  }
	  public void setAutor(Autor autor) {
		  this.autor = autor;
	  }
	  public String getGenero() {
		  return genero;
	  }
	  public void setGenero(String genero) {
		  this.genero = genero;
	  }
	  public int getEdicao() {
		  return edicao;
	  }
	  public void setEdicao(int edicao) {
		  this.edicao = edicao;
	  }
	  // abaixo os construtores, com parametros e sem parametros 
	  public Livro(String titulo, Autor autor, String genero, int edicao) { //construtor com os parametros
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.genero = genero;
		this.edicao = edicao;
	  }
	  public Livro() {} // construtor vazio
	  
	  public void info() {
		  System.out.println("Titulo Livro: "+ titulo);
		  System.out.println(" Genero: "+ genero);
		  System.out.println("Edicao: "+ edicao);
		  autor.info();
	  }
      
      
      
}
