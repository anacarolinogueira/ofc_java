/*
4. Faça um algoritmo que leia a altura e o sexo de uma pessoa e mostre se ela está abaixo, dentro ou acima do peso
   ideal, utilizando as fórmulas do exercício 3 da lista de algoritmos sequenciais.
 */

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me fale sua altura: ");
        double altura = sc.nextDouble();
        System.out.println("Me diga seu peso: " );
        double peso = sc.nextDouble();

        double IMC = peso/ Math.pow(altura,2);

        if(IMC <= 18.5 ){
            System.out.println(" ABAIXO DO PESO !");
        } else if ( IMC > 18.5 && IMC <=24.9) {
            System.out.println("DENTRO DO PESO !");
        } else {
            System.out.println("ACIMA DO PESO !");
        }

    }
}
