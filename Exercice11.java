package Tp1_java;

import java.util.Scanner;

public class Exercice11 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Entrer un nombre entier positif:");
        int nombre = sc.nextInt();
        long fac = 1;
        for (int i = 1; i <= nombre; i++) {
            fac *= i;
        }
        System.out.println("La factorielle de " + nombre + " est : " + fac);
    }
    
}
