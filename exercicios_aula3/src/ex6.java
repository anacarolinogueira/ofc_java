/*
6. Crie um vetor de inteiros com o tamanho N. Em seguida, solicite ao usuário que informe um número inteiro.
Adicione esse número ao vetor apenas se ele não estiver presente.
Imprima o vetor resultante.

 */

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Qual vai ser o tamanho do vetor?: ");
        int n = sc.nextInt();
        int[] vetor = new int[n];
        System.out.print("Me diga um numero: ");
        int num = sc.nextInt();

        for (int i = 0; i < vetor.length; i++) {
            if(vetor[i]!=num ){
                vetor[i]= num;
            }

        }

        for (int i = 0; i < vetor.length; i++) {
            System.out.println(vetor[i] + " ");
        }
        sc.close();

    }
}
