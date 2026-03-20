/*
6. Faça um algoritmo que leia dois números inteiros e mostre o resultado da multiplicação entre eles, se ambos forem
   positivos; ou a soma, se pelo menos um deles for negativo.
 */

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);System.out.println("Me de dois numeros inteiros");
        System.out.println("Primeiro numero: ");
        int num1= sc.nextInt();
        System.out.println("Segundo numero: ");
        int num2 = sc.nextInt();

        if( num1 > 0 && num2 > 0){
            System.out.println(num1 + "x" +  num2 + "=" + (num1*num2));
        } else if (num1<0 || num2<0) {
            System.out.println(num1 + "+" +  num2 + "=" + (num1+num2));
        }

    }
}

