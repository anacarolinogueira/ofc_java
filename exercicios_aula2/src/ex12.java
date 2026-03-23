/*
Sequência de Fibonacci:
Faça um algoritmo que imprima os primeiros $n$ termos da sequência de Fibonacci, onde $n$ é fornecido pelo usuário.
(Ex: 0, 1, 1, 2, 3, 5, 8, 13...)
 */

import java.util.Scanner;

public class ex12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        int a = 0;
        int b = 1;
        int proximo = 0;
        for (int i = 1; i <= num; i++) {
            System.out.print(a + " ");
            proximo = a + b;
            a = b;
            b = proximo;

        }
    }
}
