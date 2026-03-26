/*
12. Crie um vetor de floats com 10 elementos. Crie um novo vetor que contenha apenas os elementos do vetor que são maiores que 5.
Imprima o novo vetor.
 */

import java.util.Scanner;
import java.util.Locale;

public class ex12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        float[] vetor = new float[10];
        int contador = 0;

        System.out.println("Digite 10 numeros reais: ");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextFloat();
        }

        for (int i = 0; i < 10; i++) {
            if (vetor[i] > 5) {
                contador++;
            }
        }
        float[] vetorMaioresQue5 = new float[contador];

        int j = 0;
        for (int i = 0; i < 10; i++) {
            if (vetor[i] > 5) {
                vetorMaioresQue5[j] = vetor[i];
                j++;
            }
        }

        System.out.print("Novo vetor com os numeros maiores que 5: ");
        for (int i = 0; i < vetorMaioresQue5.length; i++) {
            System.out.print(vetorMaioresQue5[i] + " ");
        }

    }
}

