//5. Faça um algoritmo que leia um número inteiro e mostre se ele é múltiplo de 3 e de 5 ao mesmo tempo.

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de um numero inteiro: ");
        int num = sc.nextInt();
        int resto_3 = num % 3;
        int resto_5 = num % 5;

        if(resto_5 == 0 && resto_3 ==0){
            System.out.println("O numero " + num + " e multiplo de 3 e 5 ao mesmo tempo");
        }else{
            System.out.println("O numero " + num + " nao e multiplo de 3 e 5 ao mesmo tempo");
        }

    }
}
