//2. Faça um algoritmo que leia três números inteiros e mostre o menor deles.

import java.util.Scanner;

public class ex2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de dois numeros inteiros");
        System.out.println("Primeiro numero: ");
        int num1= sc.nextInt();
        System.out.println("Segundo numero: ");
        int num2 = sc.nextInt();
        System.out.println("Terceiro numero: ");
        int num3 = sc.nextInt();
        int menor_numero= 0;
        if (num1<num2 && num1<num3){
            menor_numero = num1;
        } else if (num2<num1 && num2<num3) {
            menor_numero = num2;
        } else{
            menor_numero = num3;
        }

        System.out.println("O numero menor e: " + menor_numero);
    }
}
