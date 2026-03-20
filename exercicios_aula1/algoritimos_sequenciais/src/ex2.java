//2. Faça um algoritmo que leia um número inteiro e mostre o seu dobro, triplo e quadruplo.

import java.util.Scanner;

public class ex2 {
    public static void main (String [] args){
        System.out.println("Me diga um numero inteiro: ");
        Scanner sc = new Scanner(System.in);
        int numero_inteiro = sc.nextInt();
        int dobro = numero_inteiro * 2;
        int triplo = numero_inteiro * 3;
        int quadruplo = numero_inteiro * 4;

        System.out.println("O dobro do numero inteiro e:" + dobro);
        System.out.println("O triplo do numero inteiro e: " + triplo);
        System.out.println("O dobro do numero inteiro e: " + quadruplo);

    }
}
