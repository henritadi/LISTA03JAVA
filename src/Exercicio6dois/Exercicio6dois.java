package Exercicio6dois;

import java.util.Scanner;

public class Exercicio6dois {
    public static void main(String[] args) {
        Scanner receba = new Scanner(System.in);
        double altura, peso, IMC;

        System.out.println("Informe sua altura:");
        altura = receba.nextDouble();

        System.out.println("Agora informe seu peso:");
        peso = receba.nextDouble();

        IMC = peso / (altura * altura);
        System.out.println(IMC);

        if (IMC < 18.5) {
            System.out.println("magro");
        } else if (IMC >= 18 && IMC < 25) {
            System.out.println("normal");
        } else if (IMC >= 25 && IMC < 30) {
        	
        } else {
            System.out.println("acima do peso");
        }
        receba.close();
    }
}