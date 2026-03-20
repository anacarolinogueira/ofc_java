// 8. Faça um algoritmo que leia o número de dias trabalhados por um funcionário e o valor da sua diária e calcule o seu
//   salário.

import java.util.Scanner;

public class ex8 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me informe os dias trabalhados: ");
        int dias_trabalhados = sc.nextInt();
        System.out.println("Me informe o valor da diaria: ");
        double valor_diaria = sc.nextDouble();

        double salario = dias_trabalhados * valor_diaria;

        System.out.println("Salario: " + salario);


    }
}
