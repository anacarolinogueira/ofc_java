//3. Faça um algoritmo que leia um número inteiro e mostre se ele é par ou ímpar.

import java.util.Scanner;

 class ex3 {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("Me de um numero inteiro: ");
         int num= sc.nextInt();
         int resto = num % 2;
         if (resto == 0){
             System.out.println("O numero " + num + " e par");
         }else{
             System.out.println("O numero " + num + " e impar");
         }
     }
}
