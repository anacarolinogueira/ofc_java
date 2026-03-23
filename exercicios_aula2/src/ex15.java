/*
15) Conversão de Binário:
Faça um algoritmo que leia um número inteiro decimal e mostre o seu equivalente em binário utilizando estruturas de repetição.
 */

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me informe seu nome: ");
        int num_decimal = sc.nextInt();
        int num_original = num_decimal;
        String binario = "";
        if (num_decimal == 0) {
            binario = "0";
        } else {

            while (num_decimal > 0) {
                int resto = num_decimal % 2;
                binario = resto + binario;
                num_decimal = num_decimal / 2;
            }
        }
        System.out.println("O número " + num_original + " em binário é: " + binario);
    }
}
