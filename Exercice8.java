package Tp1_java;

import java.util.Scanner;

public class Exercice8 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
               int annee;
       System.out.println("Entrer une année:");
       annee=sc.nextInt();
       if (annee%4==0 && annee%100!=0 || annee%400==0) {
           System.out.println(annee+" est une année bissextile.");
       } else {
           System.out.println(annee+" n'est pas une année bissextile.");
       }
       sc.close();

      }
}
