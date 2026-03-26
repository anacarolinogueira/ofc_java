/*
19. Crie um vetor de floats com 8 elementos.
Calcule a média aritmética de todos os valores. Em seguida, percorra o vetor novamente e imprima apenas os valores que estão acima da média calculada.

 */

import java.util.Scanner;
import java.util.Locale;

public class ex19 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        float[] vetor = new float[8];
        float soma = 0;
        float media;

        System.out.println("Digite 8 números reais: ");
        for (int i = 0; i < 8; i++) {
            vetor[i] = sc.nextFloat();
            soma = soma + vetor[i];
        }

        media = soma / 8;

        System.out.println("Media Aritimetica: "+ media);

        System.out.print("Valores acima da média: ");
        for (int i = 0; i < 8; i++) {
            if (vetor[i] > media) {
                System.out.print(vetor[i] + " ");
            }
        }

        System.out.println();

        sc.close();

    }
}
