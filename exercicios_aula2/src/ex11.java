/*
11) Números Primos: Faça um algoritmo que leia um número inteiro positivo e determine se ele é um número primo
(divisível apenas por 1 e por ele mesmo)
 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        int contador = 0;
        for (int i = 1; i <= num; i++) {
            if(num % i == 0){
                contador++;
            }
        }
        if (contador == 2){
            System.out.println(num+" e um numero primo ");

        }
    }

}
