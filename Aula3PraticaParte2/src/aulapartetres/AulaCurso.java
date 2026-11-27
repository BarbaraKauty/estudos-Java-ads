package aulapartetres;

public class AulaCurso {

		String nome;
		double mensalidade;
		
		
		
		public AulaCurso(String nome, double mensalidade) {
			super();
			this.nome = nome;
			this.mensalidade = mensalidade;
		}



		void info() {
			System.out.println("Nome Curso: " + nome);
			System.out.println("Mensalidade Curso: " + mensalidade);
		}

	}

