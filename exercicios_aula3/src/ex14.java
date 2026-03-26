/*
14. Crie um vetor de inteiros com 10 elementos. Calcule e imprima a soma dos elementos nas posições pares do vetor.
 */

import java.util.Scanner;

public class ex14 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int soma = 0;

        System.out.println("Digite 10 numeros inteiros: ");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                soma = soma + vetor[i];
            }
        }

        System.out.println("Soma dos elementos nas posições pares: " + soma);

        sc.close();

    }
}
