package org.example;

import java.util.Scanner;

public class primeNoInRange {
    static boolean primeNos(int n){
        for(int i = 2; i < n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input n1: ");
        int n1 = sc.nextInt();
        System.out.println("Input n2: ");
        int n2 = sc.nextInt();
        for(int i = n1; i < n2; i++){
            if(primeNos(i)){
                System.out.print(i + " ");
            }
        }
    }
}
