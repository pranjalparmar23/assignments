package org.example;

import java.util.Scanner;

public class perfectNo {
    static boolean perfectNumbers(int n){
        int sum = 0;
        for(int i = 1; i < n; i++){
            if(n % i == 0) {
                sum += i;
            }
        }
        if(sum == n){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();
        for(int i = 1; i < n; i++){
            if(perfectNumbers(i)){
                System.out.print(i+" ");
            }
        }
    }
}
