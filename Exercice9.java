package Tp1_java;

import java.util.Scanner;

public class Exercice9 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        
       System.out.println("Entrer les longueurs des cotes du triangle:");
       a = sc.nextInt();
       b = sc.nextInt();
       c = sc.nextInt();

       if (a + b > c && a + c > b && b + c > a) {
           if (a == b && b == c) {
               System.out.println("Le triangle est équilatéral.");
           } else if (a == b || a == c || b == c) {
               System.out.println("Le triangle est isocèle.");
           } else {
               System.out.println("Le triangle est scalène.");
           }
       } else {
           System.out.println("Les longueurs saisies ne forment pas un triangle valide.");
       } 

        sc.close();

    }
    
}
