/*
5. Crie um vetor de inteiros com 10 elementos.
Em seguida, solicite ao usuário que informe um valor e verifique se esse valor está presente no Array.
Imprima o resultado da busca.
 */


import java.util.Scanner;

public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] vetor = {1,2,3,4,5,6,7,8,9,10};
        System.out.print("Me informe um valor: ");
        int a = sc.nextInt();

        for (int i = 0; i < vetor.length ; i++) {
            if(vetor[i] == a ){
                System.out.println("O numero " + a + " esta no vetor");
            }

        }

        sc.close();

    }
}
