/*
4. Crie um programa que declare um Array de inteiros com um tamanho fixo (ex: 5 posições).
Solicite ao usuário que preencha todas as posições desse vetor com valores inteiros.
Em seguida, imprima o Array completo e a soma de todos os valores armazenados.
 */

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[5];
        int soma = 0;

        for (int i = 0; i < vetor.length; i++) {
            System.out.println("Digite um valor:" );
            vetor[i]=sc.nextInt();
            soma+= vetor[i];
        }

        System.out.print("Vetor completo: ");
        for (int i = 0; i < vetor.length ; i++) {
            System.out.print(vetor[i] + " ");
        }

        System.out.println("\nSoma de todos os valores: "+ soma);

        sc.close();
    }
}
