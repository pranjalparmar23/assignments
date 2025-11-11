package org.example;
import java.util.Scanner;

public class digitSum {
    private static int digit(int n){
        int sum = 0;
        while(n > 0 || sum > 9){
            if(n == 0){
                n = sum;
                sum = 0;
            }
            int remainder = n % 10;
            sum = sum + remainder;
            n = n / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        int n = sc.nextInt();
        System.out.println(digit(n));
    }
}
