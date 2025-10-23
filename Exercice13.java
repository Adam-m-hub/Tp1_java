package Tp1_java;

import java.util.Scanner;

public class Exercice13 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Entrer un nombre entier positif:");
        int n = sc.nextInt();
        boolean estPremier = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                estPremier = false;
               break;
            }
        }
        if (estPremier) {
            System.out.println(n + " est un nombre premier.");
        } else {
            System.out.println(n + " n'est pas un nombre premier.");
        }
    }
    
}
