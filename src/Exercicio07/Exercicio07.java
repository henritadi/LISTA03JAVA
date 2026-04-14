package Exercicio07;
import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner receba = new Scanner(System.in);
        double valorCompra = 0.0;
        double Desconto = 0.0;
        double valor = 0.0;

        System.out.println("Digite o valor da compra:");
        valorCompra = receba.nextDouble();

        if (valorCompra <= 100) {
            System.out.println("Sem desconto");
            Desconto = 0.0;
        } else {
            System.out.println("Ganhou 10% de desconto");
            Desconto = 0.10;
        }

   
        double valorDoDesconto = valorCompra * Desconto;
        valor = valorCompra - valorDoDesconto;

        System.out.println("Valor da compra: R$ " + valorCompra);
        System.out.println("Desconto : R$ " + valorDoDesconto);
        System.out.println("Valor: R$ " + valor);

        receba.close();
    }
}
