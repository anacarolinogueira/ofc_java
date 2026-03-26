/*
9. Crie um vetor de inteiros com 5 elementos.
Em seguida, crie um novo vetor que contenha apenas os elementos do vetor que são múltiplos de 3.
Imprima o novo vetor.
 */

public class ex9 {
    public static void main(String[] args) {
        int[] vetor = {2, 4, 9, 3, 12};
        int contador = 0;
        int[] vetorMultiplos = new int[contador];
        int j = 0;


        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 3 == 0) {
                contador++;
            }
        }

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 3 == 0) {
                vetorMultiplos[j] = vetor[i];
                j++;
            }
        }

        System.out.print("Múltiplos de 3: ");
        for (int i = 0; i < vetorMultiplos.length; i++) {
            System.out.print(vetorMultiplos[i] + " ");
        }
    }
}
