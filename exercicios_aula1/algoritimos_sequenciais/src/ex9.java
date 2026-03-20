//9. Faça um algoritmo que leia o preço de um produto e mostre o seu valor com desconto de 10%.

import java.util.Scanner;

public class ex9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Preco do produto: ");
        double preco = sc.nextDouble();
        double preco_desconto = preco * (10.0/100.0);

        System.out.println("Preco com desconto: "+ preco_desconto);



    }


}
