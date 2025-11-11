package org.example;
import java.util.Scanner;

public class Armstrong {

    //to calculate x is raised to power of y
    static int power(int x, int y){
        if(y == 0){
            return 1;
        }
        if(y == 1){
            return x;
        }
        if(y % 2 == 0){
            return power(x, y / 2) * power(x, y / 2);
        }
        return x * power(x, y / 2) * power(x, y / 2);
    }

    //function to count digits
    static int order(int n){
        int count = 0;
        while(n > 0){
            count++;
            n = n / 10;
        }
        return count;
    }

    static boolean armstrong(int n){
        int x = order(n);
        int original = n;
        int sum = 0;
        while(n > 0){
            int rem = n % 10;
            n = n / 10;
            sum += power(rem, x);
        }
        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int n = sc.nextInt();
        System.out.println(armstrong(n));
    }
}
