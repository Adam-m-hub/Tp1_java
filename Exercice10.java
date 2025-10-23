package Tp1_java;

import java.util.Scanner;

public class Exercice10 {
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.print("Entrer un nombre:");
       int nombre = sc.nextInt();
       System.out.println("Table de multiplication de " + nombre + ":");
       for (int i = 1; i <= 10; i++) {
           System.out.println(nombre + " x " + i + " = " + (nombre * i));
       }

    }
    
}
