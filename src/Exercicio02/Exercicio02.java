package Exercicio02;

import java.util.Scanner;

public class Exercicio02 {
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
            System.out.println("tu esta abaixo do peso");
        } else if (IMC >= 18.5 && IMC < 25) {
            System.out.println("Peso normal");
        } else if (IMC >= 25 && IMC < 30) {
            System.out.println("Sobrepeso");
        } else if (IMC >= 30 && IMC < 40) {
            System.out.println("Obesidade");
        } else {
            System.out.println("Obesidade mórbida");
        }
    }
}