//3. Crie um vetor de floats com 4 elementos e calcule o produto dos valores armazenados no vetor.

public class ex3 {
    public static void main(String[] args){
    float[] vetor = {1,2,4,5};
    float produto = 1;

        for (int i = 0; i < vetor.length; i++) {
            produto *= vetor[i];
        }
        System.out.println("o produto dos numeros e: "+ produto);
    }
}
