/*0
8. Faça um algoritmo que leia um número inteiro entre 1 e 7 e mostre o dia da semana correspondente (1 = domingo, 2 =
   segunda-feira, etc.).
 */

import java.util.Scanner;

public class ex8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de um numero inteiro: ");

        int num = sc.nextInt();

        if(num == 1){
            System.out.println("Domingo");
        } else if(num == 2){
            System.out.println("Segunda-feira");
        } else if(num == 3){
            System.out.println("Terça-feira");
        } else if(num == 4){
            System.out.println("Quarta-feira");
        } else if(num == 5){
            System.out.println("Quinta-feira");
        } else if(num == 6){
            System.out.println("Sexta-feira");
        } else if(num == 7){
            System.out.println("Sábado");
        }

    }
}
