/*
8. Crie um vetor de inteiros com tamanho 10 e imprima o valor mínimo e o valor máximo armazenados no Slice.
 */

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[]  vetor = {5,3,5,45,3,5,68,7,5,9};
        int min = vetor[0];
        int max = vetor[0];
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] < min) {
                min = vetor[i];
            }
            if (vetor[i] > max) {
                max = vetor[i];
            }
        }
        sc.close();
    }
}
