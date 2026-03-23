/*
18) Estatísticas de Conjunto: Faça um algoritmo que leia a altura e o gênero (M/F) de 15 pessoas.
Ao final, mostre: a maior e a menor altura, a média de altura das mulheres e o número de homens.
 */

import java.util.Scanner;

public class ex18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double maior = 0;
        double menor = 0;
        double soma_mulheres = 0;
        int mulheres = 0;
        int homens = 0;
        double media_mulheres = 0;

        for (int i = 1; i <= 15; i++) {
            System.out.println("Pessoa " + i);
            System.out.print("Altura: ");
            double altura = sc.nextDouble();
            System.out.print("Genero (M/F): ");
            char genero = sc.next().charAt(0);

            if (i == 1) {
                maior = altura;
                menor = altura;
            }
            if (altura > maior) {
                maior = altura;
            }
            if (altura < menor) {
                menor = altura;
            }
            if (genero == 'F' || genero == 'f') {
                soma_mulheres = soma_mulheres + altura;
                mulheres++;
            } else if (genero == 'M' || genero == 'm') {
                homens++;
            }
        }
        if (mulheres > 0) {
            media_mulheres = soma_mulheres / mulheres;
        }

        System.out.println("Maior altura: " + maior);
        System.out.println("Menor altura: " + menor);
        System.out.println("Media das mulheres: " + media_mulheres);
        System.out.println("Numero de homens: " + homens);
    }
}
