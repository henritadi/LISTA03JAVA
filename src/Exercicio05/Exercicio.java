package Exercicio05;

import java.util.Scanner;

class Exercicio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		int dia;
		System.out.println("Digite um numero para o dia da Semana");
		dia = receba.nextInt();
		
		switch(dia) {
		case 1:
			System.out.println("Domingo Fim de semana");
			break;
		case 2: 
			System.out.println("Segunda Dia útil");
			break;
		case 3: 
			System.out.println("Terça Dia útil");
			break;
		case 4: 
			System.out.println("Quarta Dia útil");
			break;
		case 5: 
			System.out.println("Quinta Dia útil");
		case 6: 
			System.out.println("Sexta Dia útil");
			break;
		case 7: 
			System.out.println("Sábado Fim de semana");
			break;
		default:
			System.out.println("Dia invalido");
		}
		
		receba.close();

	}

}
