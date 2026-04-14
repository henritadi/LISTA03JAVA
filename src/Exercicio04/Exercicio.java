package Exercicio04;

import java.util.Scanner;

public class Exercicio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner receba = new Scanner(System.in);
		int option;
		double cal = 0;
		
		
		System.out.println("PRATOS");
		System.out.println("1 - Vegetariano - 180 cal ");
		System.out.println("2 - Peixe - 230 cal");
		System.out.println("3 - Frango - 250 cal");
		System.out.println("3 - Carne - 350 cal");
		
		System.out.println("Escolha um prato");
		option = receba.nextInt();
		
        switch(option) {
        case 1: cal += 180; break;
        case 2: cal += 230; break;
        case 3: cal += 250; break;
        case 4: cal += 350; break;
        }
        
		
		System.out.println("SOBREMESSAS");
		System.out.println("1 - Abacaxi - 75 cal ");
		System.out.println("2 - Sorvete diet - 110 cal");
		System.out.println("3 - Mouse diet - 170 cal");
		System.out.println("3 - Mouse de chocolate - 200 cal");
		
		System.out.println("Escolha uma Sobremessa");
		option = receba.nextInt();
		
		 switch(option) {
	        case 1: cal += 75; break;
	        case 2: cal += 110; break;
	        case 3: cal += 170; break;
	        case 4: cal += 200; break;
	        }
		
		System.out.println("1 - Chá - 20 cal ");
		System.out.println("2 - Suco de laranja - 70 cal");
		System.out.println("3 - Suco de melão - 100 cal");
		System.out.println("3 - Refrigerante diet - 65 cal");
		
		 switch(option) {
	        case 1: cal += 20; break;
	        case 2: cal += 70; break;
	        case 3: cal += 100; break;
	        case 4: cal += 65; break;
	        }
		
		
		
		System.out.println("Escolha uma Bebida");
		option = receba.nextInt();
		
		
		System.out.println("quantidade total de calorias da refeição é: " + cal + " cal");
		
		
		
		
		
		
	
	
	
	}

}

