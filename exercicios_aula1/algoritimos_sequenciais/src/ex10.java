//10. Faça um algoritmo que leia o peso de uma pessoa em quilos e converta para libras.

import java.util.Scanner;

public class ex10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Me informe seu peso: ");
        double peso_quilo = sc.nextDouble();
        double peso_libras = peso_quilo * 2.2046;

        System.out.println("Seu peso em libras e: "+ peso_libras);
    }
}
