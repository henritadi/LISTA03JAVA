package Exercicio09dois;

import java.util.Scanner;

public class Exercicio09dois {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o comprimento dos três lados do triângulo:");
        System.out.print("Lado 1: ");
        double lado1 = scanner.nextDouble();
        System.out.print("Lado 2: ");
        double lado2 = scanner.nextDouble();
        System.out.print("Lado 3: ");
        double lado3 = scanner.nextDouble();


        if (lado1 == lado2 && lado2 == lado3) {
            System.out.println("O triângulo é Equilátero (todos os lados iguais).");
        } 
        else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            System.out.println("O triângulo é Isósceles (dois lados iguais).");
        } 
        else {
            System.out.println("O triângulo é Escaleno (todos os lados diferentes).");
        }

        scanner.close();
    }
}