// 8) Faça um algoritmo que leia um número inteiro positivo e mostre todos os seus divisores.

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de um numero positivo: ");
        int num = sc.nextInt();

        System.out.println("Os dividores de " + num + " sao:");

        for (int i = 1; i<= num ; i++){
            if (num % i == 0){
                System.out.println(i);
            }
        }
    }
}
