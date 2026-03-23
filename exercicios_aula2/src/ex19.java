/*
19) O Problema de Collatz:
Receba um número inteiro positivo. Se for par, divida-o por 2; se for ímpar, multiplique por 3 e some 1.
Repita o processo até que o número se torne 1, imprimindo todos os valores da sequência
 */

import java.util.Scanner;

public class ex19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo: ");
        int numero = sc.nextInt();

        while (numero != 1) {
            System.out.print(numero + " ");

            if (numero % 2 == 0) {
                numero = numero / 2;
            } else {
                numero = numero * 3 + 1;
            }
        }

        System.out.println(1);

    }
}
