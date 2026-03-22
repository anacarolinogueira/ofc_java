/*
Faça um algoritmo que leia vários números inteiros e mostre o maior deles.
A leitura deve ser interrompida quando for lido o valor zero.
 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite alguns numeros: ");
        int num = sc.nextInt();
        int maior_numero = 0;
        while (num!= 0){
            num = sc.nextInt();

            if( num > maior_numero){
                maior_numero = num;
            }

        }
        System.out.println("O maior numero e: " + maior_numero);

    }
}
