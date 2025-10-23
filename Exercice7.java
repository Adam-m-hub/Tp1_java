package Tp1_java;

import java.util.Scanner;

public class Exercice7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int note;
        System.out.println("Entrer votre note:");
        note = sc.nextInt();
        if (note >= 16) {
            System.out.println("Votre note est: A");
        } else if (note >= 14) {
            System.out.println("Votre note est: B");
        } else if (note >= 12) {
            System.out.println("Votre note est: C");
        } else if (note >= 10) {
           System.out.println("Votre note est: D");
       } else {
           System.out.println("Votre note est: F");
       }
        sc.close();
    }   
    
}
