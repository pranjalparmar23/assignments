package org.example;
import java.util.*;

public class PrimeChecker {
    static boolean isPrime(int n){
        if(n == 0 || n == 1){
            System.out.println("Number is not a prime ");
            return false;
        }
        for(int i = 2; i < n; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        int n = sc.nextInt();
        if(isPrime(n)){
            System.out.println("Number is Prime");
        }
        else{
            for(int i = 2; i < n; i++){
                if(n % i == 0){
                    System.out.println(i);
                }
            }
        }
    }
}
