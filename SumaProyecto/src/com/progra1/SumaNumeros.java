package com.progra1;

import java.util.Scanner;

public class SumaNumeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer numero: ");
        double a = sc.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        double b = sc.nextDouble();
        double suma = a + b;
        System.out.println("Resultado: " + suma);
        sc.close();
    }
}
