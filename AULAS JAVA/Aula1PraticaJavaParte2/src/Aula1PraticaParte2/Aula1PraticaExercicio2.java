package Aula1PraticaParte2;

import java.util.Scanner;

public class Aula1PraticaExercicio2 {

	public static void main(String[] args) {
		/* CONTINUAÇÃO DA AULA PRATICA 1 - EXERCICIO 2 ( O EXERCICIO 1 FOI O DE IMC)
		 * Leonidas é questionado sobre quantos soldados seus 300 espartanos irão enfrentar
		 * ajude leonidas fazendo um pequeno jogo de adivinhaçao em que o jogador deve fazer um palpite.
		 * Se o palpite for abaixo ou acima do valor correto, imprima mensagens adequadas informando o fato
		 * o valor correto para ganhar a adivinhaçao é 10.000
		 */
        Scanner teclado = new Scanner(System.in);
        int palpite;
        int valorCorreto = 10000;
        
        System.out.println("Digite seu palpite: ");
        palpite = teclado.nextInt();
        String msg;
        
        
        while(palpite != valorCorreto) {
        	msg = palpite>valorCorreto?"Um pouco menos...": "Um pouco maior! ";
        		
        	/*if(palpite>valorCorreto) {
        		System.out.println("Um pouco menos...");
        	}
        	else {
        		System.out.println("Um pouco maior! ");
        	}*/
            System.out.println("Digite outro palpite: ");
            palpite = teclado.nextInt();
        }
        System.out.println("Parabéns, você acertou!! ");
	}

}
