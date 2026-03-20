//4. Faça um algoritmo que leia três números reais e mostre a média ponderada entre eles, com pesos 2, 3 e 5,

import java.util.Scanner;

public class ex4 {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me diga tres numeros reais: ");
        double n1 = sc.nextDouble();
        System.out.printf("\n");
        double n2 = sc.nextDouble();
        System.out.printf("\n");
        double n3 = sc.nextDouble();

        double media_pond= ((n1*2) + (n2+3) + (n3+5) )/(2+3+5);

        System.out.println("A media ponderada entre esses numeros e: "+ media_pond);

    }
}
