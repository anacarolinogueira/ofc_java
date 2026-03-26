/*
17. Desenvolva um programa que leia um vetor (array) de inteiros com um tamanho pré-definido.
O programa deve verificar se os elementos do vetor estão dispostos em ordem crescente.
Caso o vetor não esteja ordenado, aplique um algoritmo de ordenação para organizá-lo.
Ao final, exiba o vetor original (ou o estado de erro) e o vetor devidamente ordenado.

 */

import java.util.Scanner;

public class ex17 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int num = sc.nextInt();
        int[] vetor = new int[num];
        int[] vetorOriginal = new int[num];
        boolean crescente = true;
        int temp;


        System.out.println("Digite os valores de cada elemento do vetor: ");
        for (int i = 0; i < num; i++) {
            vetor[i] = sc.nextInt();
            vetorOriginal[i] = vetor[i];
        }

        for (int i = 0; i < num - 1; i++) {
            if (vetor[i] > vetor[i + 1]) {
                crescente = false;
                break;
            }
        }

        if (!crescente) {
            for (int i = 0; i < num - 1; i++) {
                for (int j = 0; j < num - 1 - i; j++) {
                    if (vetor[j] > vetor[j + 1]) {
                        temp = vetor[j];
                        vetor[j] = vetor[j + 1];
                        vetor[j + 1] = temp;
                    }
                }
            }

            System.out.print("Vetor Original: ");
            for (int i = 0; i < num; i++) {
                System.out.print(vetorOriginal[i] + " ");
            }

            System.out.print("\nVetor Ordenado: ");
            for (int i = 0; i < num; i++) {
                System.out.print(vetor[i] + " ");
            }

        } else {
            System.out.println("O vetor esta em ordem crescente!");
        }

        sc.close();

    }
}
