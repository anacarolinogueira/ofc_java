/*
15. Escreva um programa que leia um número inteiro positivo n e gere um vetor com os n primeiros números primos.
 */

import java.util.Scanner;

public class ex15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int num = sc.nextInt();
        int[] vetor = new int[num];
        int numPrimos = 0;
        int numTeste = 2;

        while (numPrimos < num) {
            boolean primo = true;
            for (int i = 2; i < numTeste; i++) {
                if (numTeste % i == 0) {
                    primo = false;
                    break;
                }
            }
            if (primo) {
                vetor[numPrimos] = numTeste;
                numPrimos++;
            }
            numTeste++;
        }

        System.out.print("Os primeiros números primos são: ");
        for (int i = 0; i < num; i++) {
            System.out.print(vetor[i] + " ");
        }
        System.out.println();

        sc.close();

    }
}
