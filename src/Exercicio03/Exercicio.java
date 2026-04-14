package Exercicio03;
import java.util.Scanner;

public class Exercicio {
    public static void main(String[] args) {
        Scanner receba = new Scanner(System.in);
        double saldo = 0.0;
        double valorCredito = 0.0;
        double percentual = 0.0;

        System.out.println("Digite o saldo médio:");
        saldo = receba.nextDouble();

        if (saldo <= 500) {
            percentual = 0.0;
        } else if (saldo <= 1000) {
            percentual = 0.30;
        } else if (saldo <= 3000) {
            percentual = 0.40;
        } else {
            percentual = 0.50;
        }

        valorCredito = saldo * percentual;

        System.out.println("Saldo médio: R$ " + saldo);
        System.out.println("Valor do crédito: R$ " + valorCredito);
       ;
        
        receba.close();
    }
}
