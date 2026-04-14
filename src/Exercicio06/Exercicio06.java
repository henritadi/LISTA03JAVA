package Exercicio06;

import java.util.Scanner;

public class Exercicio06 {

	public static void main(String[] args) {
		Scanner receba = new Scanner(System.in);
		double num1, num2, resultado = 0;
		char operador;

		System.out.println("digite um numero");
		num1 = receba.nextInt();
		System.out.println("digite um uperador (+,-,*,/)");
		operador = receba.next().charAt(0);
		System.out.println("digite outro numero");
		num2 = receba.nextInt();

		switch (operador) {
		case '+':
			resultado += num1 + num2;
			break;
		case '-':
			resultado += num1 - num2;
			break;
		case '*':
			resultado += num1 * num2;
			break;
		case '/':
			resultado += num1 / num2;
			break;
		default:
			System.out.println("opcao invalida");
			break;
		}

		System.out.println("resultado = " + resultado);

	}

}
