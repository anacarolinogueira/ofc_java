//7. Faça um algoritmo que leia um número inteiro e mostre o seu sucessor e antecessor.

import java.util.Scanner;

public class ex7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de um numero inteiro: ");
        int numero_inteiro = sc.nextInt();
        int antecessor = numero_inteiro - 1;
        int sucessor = numero_inteiro + 1;
        System.out.println("Antecessor: " + antecessor);
        System.out.println("Sucessor: " + sucessor);

    }
}
