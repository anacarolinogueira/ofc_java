/*
20) Caixa Eletrônico Simulado:
Faça um algoritmo que leia um valor de saque (inteiro) e informe quantas notas de cada valor serão entregues.
Considere notas de 50, 20, 10, 5 e 1 real.
O algoritmo deve priorizar as notas de maior valor.
 */

import java.util.Scanner;

public class ex20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Qual e o valor do saque? : ");
        int valor = sc.nextInt();

        int nota50 = valor / 50;
        valor = valor % 50;

        int nota20 = valor / 20;
        valor = valor % 20;

        int nota10 = valor / 10;
        valor = valor % 10;

        int nota5 = valor / 5;
        valor = valor % 5;

        int nota = valor;

        System.out.println("Notas de 50: " + nota50);
        System.out.println("Notas de 20: " + nota20);
        System.out.println("Notas de 10: " + nota10);
        System.out.println("Notas de 5: " + nota5);
        System.out.println("Notas de 1: " + nota);

    }
}
