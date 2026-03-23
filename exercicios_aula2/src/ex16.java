/*
16) Cálculo de Potência:
Faça um algoritmo que calcule o valor de A elevado a B (A^B), onde A e B são fornecidos pelo usuário, sem utilizar funções prontas de exponenciação
(use repetição).
 */

import java.util.Scanner;

public class ex16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base: ");
        int base = sc.nextInt();
        System.out.print("Digite o expoente: ");
        int expoente = sc.nextInt();
        int multiplicacao = 1;

        for (int i = 1; i <= expoente; i++) {
            multiplicacao = multiplicacao * base;
        }

        System.out.println(base + " elevado a " + expoente + " é: " + multiplicacao);
    }
}
