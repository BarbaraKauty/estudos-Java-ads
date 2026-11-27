package Aula1PraticaPOOJava;

import java.util.Scanner;

public class Aula1PraticaIMC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
	int peso;  //começamos já criando as variaveis de peso e altura primeiro, que usam int e double como pedido
	double altura;
	
    System.out.println("Digite Peso seguido da Altura: ");
	Scanner teclado = new Scanner(System.in); //aqui estamos fazendo a leitura dos dados. Interagir com o teclado
	peso = teclado.nextInt();
	altura = teclado.nextDouble();
	
	double imc = peso / (altura * altura); // o cálculo é peso dividido (/) pela altura multiplicado (*) 
	System.out.printf("IMC: %.2f", + imc);
	
	
	
	
}}

//Nessa primeira aula 1 - prática temos o exercício 1 - IMC
//Obtenha a entrada padrão peso (int), a altura (double) e imprima o IMC (Índice de Massa Corpórea)
//IMC = peso em quilogramas dividido pela altura em emtros elevada ao quadrado 