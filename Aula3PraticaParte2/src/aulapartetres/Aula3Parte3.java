package aulapartetres;

public class Aula3Parte3 {

	public static void main(String[] args) {
		AulaAluno a1 = new AulaAluno ("Mario", 111, 0.1, new AulaCurso("Engenharia", 1000));
		
		
		a1.info();
		System.out.println("Pagamento:  " + a1.pagamento());

	}

}
