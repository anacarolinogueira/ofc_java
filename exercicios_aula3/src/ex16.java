//16. Faça um programa que leia dois vetor de inteiros de tamanho n e gere um terceiro vetor que seja a soma dos dois primeiros.

import java.util.Scanner;

public class ex16 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o tamanho dos vetores: ");
        int n = sc.nextInt();
        int[] vetor1 = new int[n];
        int[] vetor2 = new int[n];
        int[] vetorSoma = new int[n];

        System.out.println("Digite os elementos do primeiro vetor: ");
        for (int i = 0; i < n; i++) {
            vetor1[i] = sc.nextInt();
        }

        System.out.println("Digite os elementos do segundo vetor: ");
        for (int i = 0; i < n; i++) {
            vetor2[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            vetorSoma[i] = vetor1[i] + vetor2[i];
        }

        System.out.print("Novo vetor: ");
        for (int i = 0; i < n; i++) {
            System.out.print(vetorSoma[i] + " ");
        }

        sc.close();

    }
}
