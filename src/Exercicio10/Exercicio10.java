package Exercicio10;

import java.util.Scanner;

public class Exercicio10 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Digite o valor unitário do produto: R$ ");
		double valorUnitario = scanner.nextDouble();

		System.out.print("Digite a quantidade comprada: ");
		int quantidade = scanner.nextInt();

		
		double percentualIpi = 15.0; 

		
		double valorTotalSemImposto = valorUnitario * quantidade;
		double valorIpi = valorTotalSemImposto * (percentualIpi / 100);
		double valorFinalComImposto = valorTotalSemImposto + valorIpi;

		
		System.out.println("\n--- Resumo da Compra ---");
		System.out.println("Valor total sem imposto: R$ " + valorTotalSemImposto);
		System.out.println("Valor do IPI (" + percentualIpi + "%): R$ " + valorIpi);
		System.out.println("Valor final a pagar: R$ " + valorFinalComImposto);

		scanner.close();
	}

}