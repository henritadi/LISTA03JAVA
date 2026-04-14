package Exercicio08;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner receba = new Scanner(System.in);
        String usuario, senha;

        System.out.println("Digite seu nome de usuario:");
        usuario = receba.nextLine();

        System.out.println("Digite sua senha:");
        senha = receba.nextLine();


        if (usuario.equals("admin") && senha.equals("123")) {
            System.out.println("acesso permitido");
        } else {
            System.out.println("acesso negado");
        }
        
        receba.close(); 
    }
}
