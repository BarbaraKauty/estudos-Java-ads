package projetolivro;

public class Autor {
        private String nome; //atributo nome privado
        private String nacionalidade;  // atributo nacionalidade privado
        private String email; // atributo email privado
        
        
		public String getNome() {   // feito os get e set conceito de encapsulamento para nao serem acessados livremente por quem tiver uso da classe
			return nome;
		}
		public void setNome(String nome) {
			this.nome = nome;
		}
		public String getNacionalidade() {
			return nacionalidade;
		}
		public void setNacionalidade(String nacionalidade) {
			this.nacionalidade = nacionalidade;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		
		public Autor() {}   // criado dois construtores um vazio sem parametros, e abaixo recebendo os parametros string nome, nacionalidade e email
		public Autor(String nome, String nacionalidade, String email) {
			super();
			this.nome = nome;
			this.nacionalidade = nacionalidade;
			this.email = email;
		}
        void info() {  // void info que nao devolve nada mas imprimi na tela as informacoes 
        	System.out.println("Nome Autor:  " + nome);
        	System.out.println("Nacionalidade:  " + nacionalidade);
        	System.out.println("Email:  " + email);
    }
        
}
