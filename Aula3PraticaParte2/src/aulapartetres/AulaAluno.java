package aulapartetres;

public class AulaAluno {
        String nome;
        int matricula;
        double desconto;
        AulaCurso curso;
        
        
		public AulaAluno(String nome, int matricula, double desconto, AulaCurso curso) {
			super();
			this.nome = nome;
			this.matricula = matricula;
			this.desconto = desconto;
			this.curso = curso;
		}
        
        void info() {
        	System.out.println("Nome Aluno: " + nome);
        	System.out.println("Matricula Aluno: " + matricula);
        	System.out.println("Desconto Aluno: " + desconto);
        	System.out.println("Curso: " + curso);
        	curso.info();
        	
        }
        
        double pagamento() {
        	return curso.mensalidade*(1-desconto);
        }
}
