package aulapraticatres;

public class AulaPratica3parte1 {

	public static void main(String[] args) {
		Nota mario = new Nota();
		Nota luigi = new Nota(9, 8, 7);
		System.out.println("Media do Luigi");
		luigi.resultado();
		System.out.println();
		
		mario.setNota1(9);
		mario.setNota2(10);
		mario.setFaltas(5);
		
		mario.resultado();
		
		
		mario.setNota1(4);
		mario.setFaltas(10);
		
		mario.resultado();
	}

}
