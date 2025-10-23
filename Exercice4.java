package Tp1_java;

import java.util.Scanner;

public class Exercice4 {
     public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        double m, t, imc;
        System.out.println("Entrer votre masse en kg: ");
        m=sc.nextDouble();
        System.out.println("Entre votre taille en m:" );
        t=sc.nextDouble();
        imc= m / (t*t);
        System.out.println("LE IMC est: "+imc);
    }
    
    
}
