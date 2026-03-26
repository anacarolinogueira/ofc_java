//1. Crie um vetor de inteiros com 3 elementos e imprima a soma dos valores armazenados no vetor.


public class Main {
    public static void main(String[] args) {
        int[] vetor = {1,24,1};
        int soma = 0;
        for (int i = 0; i < vetor.length; i++) {
            soma+= vetor[i];
        }
        System.out.println("A soma dos numeros e: "+ soma);


    }
}