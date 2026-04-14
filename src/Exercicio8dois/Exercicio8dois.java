package Exercicio8dois;

import java.util.Scanner;

public class Exercicio8dois {
    public static void main(String[] args) { // Removido o ';' e adicionado '{'
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        if (numero % 3 == 0 && numero % 5 == 0) {
            System.out.println("O número " + numero + " é múltiplo de 3 e 5.");
        } 
        else if (numero % 3 == 0) {
            System.out.println("O número " + numero + " é apenas múltiplo de 3.");
        } 
        else {
            System.out.println("O número " + numero + " não atende às condições específicas (múltiplo de 3).");
        }

        scanner.close();
    } 
} 