/*7. Crie um Vetor de floats com 6 elementos.
Solicite ao usuário que informe um número que será adicionado em todas as posições do vetor.
Imprima o vetor resultante.
 */


import java.util.Scanner;

public class ex7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        float[] vetor = new float[6];
        float num;

        System.out.println("Adicione numeros no vetor: ");
        for (int i = 0; i < vetor.length ; i++) {
            num= sc.nextFloat();
            vetor[i]= num;
        }

        System.out.print("Vetor: ");

        for (int i = 0; i < vetor.length ; i++) {
            System.out.print(vetor[i] + "  ");
        }
        sc.close();
    }
}
