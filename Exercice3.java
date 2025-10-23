package Tp1_java;

import java.util.Scanner;

public class Exercice3 {
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double F;
        double C;
        System.out.println("Entrer C:");
        C=sc.nextDouble();
        F= C * 9/5 + 32;
        System.out.println("Conversion Celsius --> Fahrenheit est:"+F);

    }
    
}
