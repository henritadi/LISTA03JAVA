package Exercicio7dois;

import java.util.Scanner;

public class Exercicio7dois {
    public static void main(String[] args) {
        Scanner receba = new Scanner(System.in);
        double saldo = 0.0;
        int opcao;

     
            
            System.out.println("menu");
            System.out.println("1 - Ver saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao =receba.nextInt();

         
            switch (opcao) {
                case 1:
                    System.out.println("Saldo: R$ " + saldo);
                    break;
                case 2:
                    System.out.print("Digite o valor para depositar: R$ ");
                    double valorDeposito = receba.nextDouble();
                    if (valorDeposito > 0) {
                        saldo += valorDeposito;
                        System.out.println("Depósito realizado com sucesso!");
                    } else {
                        System.out.println("Valor inválido.");
                    }
                    break;
                case 3:
                    System.out.println("Saindo do sistema.");
                    break;
                default:
                    System.out.println("Opção inválida.");
            
        
            }
            receba.close();
        }
    }
