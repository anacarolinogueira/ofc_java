// 1. Faça um algoritmo que leia dois números inteiros e mostre o maior deles.
import java.util.Scanner;
public  class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Me de dois numeros inteiros");
        System.out.println("Primeiro numero: ");
        int num1= sc.nextInt();
        System.out.println("Segundo numero: ");
        int num2 = sc.nextInt();
        int numero_maior = 0;
        if(num1 > num2){
            numero_maior = num1;
        } else{
           numero_maior = num2;

        }
        System.out.println("Numero maior: " + numero_maior);


    }
}