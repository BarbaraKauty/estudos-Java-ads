package projetointerface;

public class Carro implements Imprimivel { // assumindo o compromisso de implementar os metodos de cada interface
      String marca;
      String cor;
      int portas;
      
      
	  public Carro(String marca, String cor, int portas) {
		super();
		this.marca = marca;
		this.cor = cor;
		this.portas = portas;
	  }
      
      @Override
      public void imprimir() {
    	  System.out.println("Carro");
    	  System.out.println("Marca: " + marca);
    	  System.out.println("Portas: " + portas);
      }
      
}
