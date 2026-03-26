/*
18.Crie um vetor de inteiros com 10 elementos e solicite ao usuário que o preencha.
Em seguida, desenvolva um algoritmo que inverta a ordem dos elementos dentro do próprio vetor (o primeiro passa a ser o último, o segundo o penúltimo, e assim por diante).
Imprima o vetor após a inversão.
 */

import java.util.Scanner;

public class ex18 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int inicio = 0;
        int fim = 9;

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextInt();
        }

        while (inicio < fim) {

            int temp = vetor[inicio];
            vetor[inicio] = vetor[fim];
            vetor[fim] = temp;
            inicio++;
            fim--;

        }

        System.out.print("Vetor invertido: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(vetor[i] + " ");
        }

        sc.close();

    }
}
