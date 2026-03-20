//6. Faça um algoritmo que leia o salário de um funcionário e calcule o seu novo salário com um aumento de 15%.

import java.util.Scanner;

public class ex6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me diga seu salario: ");
        double salario = sc.nextDouble();
        double salario_aumento = salario * ((15.0/100.0)+ 1);
        System.out.println("Salario com aumento de 15% : " +salario_aumento);
    }
}
