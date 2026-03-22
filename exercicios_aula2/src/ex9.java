/*
Faça um algoritmo que leia vários números inteiros e mostre a média aritmética entre eles.
A leitura deve ser interrompida quando for lido o valor zero.
 */

import  java.util.Scanner;

public class ex9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite alguns numeros: ");

        int num = sc.nextInt();
        double soma = 0;
        double quantidade_num = 0;

        while (num != 0){
            num = sc.nextInt();
            soma+= num;
            quantidade_num += 1;

        }

        double media = soma / quantidade_num;
        System.out.println("A media e: " + media);
    }
}

