//5. Faça um algoritmo que leia a idade de uma pessoa em anos e mostre a idade em dias.

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
        System.out.println("Me diga sua idade: ");
        int idade = sc.nextInt();
        int idade_dias = idade * 365;
        System.out.println("Sua idade em dias e "+ idade_dias + " dias ");


    }
}
