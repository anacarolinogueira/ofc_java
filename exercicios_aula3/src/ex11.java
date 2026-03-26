/*
11. Crie um vetor de inteiros com tamanho 8 e solicite ao usuário que informe dois índices de elementos que deverão ser trocados de posição.
Imprima o vetor resultante.
 */

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[8];
        int temp;

        System.out.println("Digite os valores de cada elemento do vetor: ");
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = sc.nextInt();
        }

        System.out.println("Agora, digite quais numeros voce quer trocar a posicao: ");
        System.out.print("Numero 1: ");
        int num1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int num2 = sc.nextInt();

        temp = vetor[num1];
        vetor[num1] = vetor[num2];
        vetor[num2] = temp;

        System.out.print("Vetor: ");
        for (int i = 0; i < 8; i++) {
            System.out.print(vetor[i] + " ");
        }

        sc.close(); // Boa prática: fechar o objeto Scanner
    }
}
