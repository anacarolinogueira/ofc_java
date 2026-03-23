// 13) Fatorial: Faça um algoritmo que calcule o fatorial de um número inteiro fornecido pelo usuário (n!).

import java.util.Scanner;

public class ex13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um numero: ");
        int num = sc.nextInt();
        int multiplicacao = 1;

        for (int i = num; i > 1; i--) {
            multiplicacao *=i;
        }

        System.out.println( "O resoltado de " + num + "! e " + multiplicacao );
    }
}
