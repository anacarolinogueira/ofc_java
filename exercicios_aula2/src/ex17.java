/*
17) Soma de Intervalo com Condição:
Faça um algoritmo que receba dois números inteiros e calcule a soma de todos os números ímpares e múltiplos de 3 situados no intervalo entre eles.
 */

import java.util.Scanner;

public class ex17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();
        int soma = 0;
        int primeiro;
        int ultimo;

        if (num1 < num2) {
            primeiro = num1;
            ultimo = num2;
        } else {
            primeiro = num2;
            ultimo = num1;
        }

        for (int i = primeiro; i <= ultimo; i++) {
            if (i % 2 != 0 && i % 3 == 0) {
                soma = soma + i;
            }
        }

        System.out.println("A soma e " + soma);
    }

}
