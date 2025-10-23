package Tp1_java;

import java.util.Scanner;

public class Exercice12 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Entrer un nombre entier positif:");
        int n = sc.nextInt();
        int som = 0;
        for (int i = 1; i <= n; i++) {
            som += i;
        }
        System.out.println("Somme de 1 à " + n + " avec for: " + som);
        
        int somme = 0;
        int j = 1;
        while (j <= n) {
            somme += j;
            j++;
        }
        System.out.println("Somme de 1 à " + n + " avec while: " + somme);
    }
    
}
