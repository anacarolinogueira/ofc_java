/*
10. Crie um vetor de inteiros com N elementos.
Solicite ao usuário que informe um número que será adicionado ao primeiro e ao último elemento do vetor.
Imprima o vetor resultante.
 */

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int num = sc.nextInt();
        int[] vetor = new int[num];

        System.out.println("Digite os valores de cada elemento do vetor: ");
        for (int i = 0; i < num; i++) {
            vetor[i] = sc.nextInt();
        }

        System.out.print("Digite o numero que deseja somar no primeiro e no ultimo elemento: ");
        int numeroAdicionar = sc.nextInt();

        vetor[0] = vetor[0] + numeroAdicionar;
        vetor[num - 1] = vetor[num - 1] + numeroAdicionar;

        System.out.print("Vetor resultante: ");
        for (int i = 0; i < num; i++) {
            System.out.print(vetor[i] + " ");
        }

        sc.close();
    }
}
