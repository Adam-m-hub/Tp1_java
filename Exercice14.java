package Tp1_java;

import java.util.Scanner;

public class Exercice14 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.print("Entrer un nombre: ");
        int k = sc.nextInt();  
        int u0 = 1;
        int u1 = 1;

        System.out.println("Terme 1: " + u0); 
        System.out.println("Terme 2: " + u1); 
        for (int i = 3; i <= k; i++) {
            int u2 = u0 + u1;
            System.out.println("Terme " + i + ": " + u2);
            u0 = u1;
            u1 = u2;
        }
    }
    
}
