/*
7. Faça um algoritmo que leia o salário de um funcionário e calcule o seu novo salário com um aumento de 10% se o
   salário for menor que R$ 1000,00; ou de 5% se o salário for maior ou igual a R$ 1000,00.
 */

import java.util.Scanner;

public class ex7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Qual o salario do funcionario? : ");
        double salario = sc.nextDouble();
        double novo_salario = 0;
        if(salario<1000){
            novo_salario = salario * ((10.0/100.0)+1);
        }  else {
            novo_salario = salario * ((5.0/100.0)+1);
        }

        System.out.println("O valor do novo salario e: R$" + novo_salario);

    }
}
