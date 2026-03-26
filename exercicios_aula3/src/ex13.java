
/*
13. Crie um vetor de inteiros com 10 elementos. Crie um novo vetor que contenha apenas os elementos pares do vetor original.
Imprima o novo vetor.
 */

import java.util.Scanner;

public class ex13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int numPar = 0;

        System.out.println("Digite 10 numeros inteiros: ");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (vetor[i] % 2 == 0) {
                numPar++;
            }
        }

        int[] vetorPares = new int[numPar];

        int j = 0;
        for (int i = 0; i < 10; i++) {
            if (vetor[i] % 2 == 0) {
                vetorPares[j] = vetor[i];
                j++;
            }
        }

        System.out.print("Novo vetor dos numeros pares: ");

        for (int i = 0; i < vetorPares.length; i++) {
            System.out.print(vetorPares[i] + " ");
        }

        sc.close();

    }
}
