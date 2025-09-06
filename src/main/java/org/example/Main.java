package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int funcao = 0;
        double grausCelcius = 0, farenheit = 0, calculo = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n Bem vindo a conversão de temperaturas \n");

        System.out.println("Digite qual operação deseja: ");
        System.out.println("1 - Converter Celcius para Farenheit");
        System.out.println("2 - Converter Farenheit para Celcius");
        funcao = scanner.nextInt();

        if(funcao == 1){
            System.out.println("Conversão de Celcius para Farenheit foi escolhida");
            System.out.println("Digite a quantidade de graus celcius: ");
            grausCelcius = scanner.nextDouble();

            calculo = (grausCelcius * 9/5) + 32;

            System.out.println("A conversão de "+ grausCelcius + "° Celcius é: " + calculo + " Farenheit");
        }else if(funcao == 2){
            System.out.println("Conversão de Farenheit para Celcius foi escolhida");
            System.out.println("Digite a quantidade de Farenheit: ");
            farenheit = scanner.nextDouble();

            calculo = (farenheit - 32) * 5/9;

            System.out.println("A Conversão de "+ farenheit + " farenheit é: " + calculo + "° Celcius");
        }else{
            System.out.println("Valores Inválidos");
        }
    }
}