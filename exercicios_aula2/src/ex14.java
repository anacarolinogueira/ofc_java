/*
14) Validação de Dados: Faça um algoritmo que leia o nome, a idade (entre 0 e 150) e o salário (maior que zero) de uma pessoa.
O algoritmo deve continuar pedindo os dados enquanto as condições de validação não forem atendidas.
 */


import java.util.Scanner;

public class ex14 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String nome;
        int idade;
        double salario;

        do {
            System.out.println("Me informe seu nome: ");
            nome = sc.next();
            System.out.println("idade: ");
            idade = sc.nextInt();
            System.out.println("Salario: ");
            salario = sc.nextDouble();
            if(salario <= 0 ){
                System.out.println("Salario negativo! \nPor favor, informe um salario valido!");
            }
            if (idade<0 || idade> 150){
                System.out.println("Idade invalida! \nInforme uma idade valida..");
            }
        }while (idade<0 || idade>150 || salario<=0 );

        System.out.println(nome + "," + idade + "," + salario);
    }
}
