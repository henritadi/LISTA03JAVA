package Exercicio09;

import java.util.Scanner;

public class Exercicio09 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		int num;
		
		System.out.println("Diga um número");
		num = receba.nextInt();
		
		if (num >= 10 && num <= 50) {
            System.out.println("Ta dentro do intervalo");
            
		}else {
			System.out.println("Ta fora do intervalo");
	}
		receba.close();

}
}