package projetocomputador;

import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
		
		Desktop compA = new Desktop (8,4,600);
		NoteBook compB = new NoteBook(8,4,15);
		
		
		Computador comp;  //polimorfismo
		
		ArrayList <Computador> listaComputadores = new ArrayList();
		
		listaComputadores.add(compA);
		listaComputadores.add(compB);
		listaComputadores.add(new Desktop(16,8,1200));
		listaComputadores.add(new NoteBook(16,8,18));
		
		double total=0;
		for(Computador c : listaComputadores) {
			total += c.calculaValor();
		}
		
		System.out.println("Total do valor: "+ total);

	}

}
