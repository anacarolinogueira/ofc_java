//3. Faça um algoritmo que leia o peso e a altura de uma pessoa e calcule o seu IMC (Índice de Massa Corporal).

import java.util.Scanner;

public class ex3 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me diga seu peso: " );
        double peso = sc.nextDouble();
        System.out.println("Me diga sua altura: ");
        double altura = sc.nextDouble();

        double IMC = peso/ Math.pow(altura,2);

        System.out.println("O seu IMC e:" + IMC);





    }
}
