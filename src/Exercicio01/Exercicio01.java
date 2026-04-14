package Exercicio01;

import java.util.Scanner;

class Exercicio01 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num;
		
		System.out.println("Diga um número");
		num = receba.nextInt();
		
		if (num % 10 == 0) {
			System.out.println("O seu numero é divisivel por 10");
			
			
			if (num % 5 == 0) {
				System.out.println("O seu numero é divisivel por 10");
			}
			if (num % 2 == 0) {
				System.out.println("O seu numero é divisivel por 2");
			
			}
		}else {
			System.out.println("Não é divisilvel");
		}
		
	}
}
