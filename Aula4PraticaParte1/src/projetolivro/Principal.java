package projetolivro;

public class Principal {

	public static void main(String[] args) {
	     
           LivroDigital livroA = new LivroDigital("Senhor dos aneis",
        		   new Autor("Tolkien","Britanico","tolkien@email.com"),
        		   "aventura", 5, 1000, 3500);
           
           
           LivroFisico livroB = new LivroFisico("Sherlock Holmes",
        		   new Autor("Sir Arthur Conan Doyle","Britanico","arthur@email.com"),
        		   "aventura", 2, 5000, 2500);
           
           
           Livro livro;
           
           livro = livroA;
           
           livro.info();
           System.out.println("----------------");
           
           livro = livroB;
           
           livro.info();
           
          
	}

}
