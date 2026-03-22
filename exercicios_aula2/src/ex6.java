// 6) Faça um algoritmo que imprima a tabuada de multiplicação de 1 a 10 para um número fornecido pelo usuário

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me diga o numero da tabuada que deseja: ");
        int num = sc.nextInt();

        for (int i = 0; i < 11; i++) {
            System.out.println(i + "x" + num + "=" + i*num);

        }
    }
}
