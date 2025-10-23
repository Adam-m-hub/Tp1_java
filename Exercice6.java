package Tp1_java;

import java.util.Scanner;

public class Exercice6 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Veuillez saisir 3 nombres :");
        System.out.print("Entrez le nombre 1 : ");
        int a = sc.nextInt();
        System.out.print("Entrez le nombre 2 : ");
        int b = sc.nextInt();
        System.out.print("Entrez le nombre 3 : ");
        int c = sc.nextInt();

        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;

        System.out.println("Le maximum est : " + max);
    }
    
}
