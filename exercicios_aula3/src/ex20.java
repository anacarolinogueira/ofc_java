/*
20. Crie um vetor de inteiros com 10 elementos.
Solicite ao usuário que informe um número e o programa deve contar e imprimir quantas vezes esse número aparece dentro do vetor.
Se o número não aparecer nenhuma vez, informe ao usuário.

 */

import java.util.Scanner;

public class ex20 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[10];
        int contador = 0;

        System.out.println("Digite os 10 numeros do vetor: ");
        for (int i = 0; i < 10; i++) {
            vetor[i] = sc.nextInt();
        }

        System.out.print("Digite um numero: ");
        int num = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            if (vetor[i] == num) {
                contador++;
            }
        }

        if (contador > 0) {
            System.out.println("O numero " + num + " aparece " + contador + " vezes no vetor.");
        } else {
            System.out.println("O numero " + num + " nao aparece nenhuma vez no vetor.");
        }

        sc.close();

    }
}
