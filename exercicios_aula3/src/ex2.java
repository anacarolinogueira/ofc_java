/*
2. Crie um vetor de inteiros com os valores 1, 2, 3, 4 e 5. R
emova o terceiro elemento e coloque o numero 0  no lugar e imprima o vetor resultante
 */

public class ex2 {
    public static void main(String[] args){
        int[] vetor = {1,2,3,4,5};
        vetor[2] = 0;

        for (int i = 0; i < vetor.length ; i++) {
            System.out.print(vetor[i] + " ");
        }

    }
}
