/*
10. Faça um algoritmo que leia a idade de uma pessoa e mostre a sua classificação, de
acordo com a seguinte tabela:
* até 9 anos: mirim
* 10 a 13 anos: infantil
* 14 a 17 anos: juvenil
* maiores de 18 anos: adulto
 */

import  java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a idade: ");
        int idade = sc.nextInt();

        if (idade <= 9) {
            System.out.println("Classificação: mirim");
        } else if (idade <= 13) {
            System.out.println("Classificação: infantil");
        } else if (idade <= 17) {
            System.out.println("Classificação: juvenil");
        } else {
            System.out.println("Classificação: adulto");
        }

    }

}
