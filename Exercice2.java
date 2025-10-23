package Tp1_java;

import java.util.Scanner;

public class Exercice2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double r;
        double aire;
        final double pi=3.14;
        System.out.print("Entrer le rayon du cercle:");
        r=sc.nextDouble();
        aire=pi*r*r;
        System.out.println("L'aire du cercle est : "+aire);

    }
}
