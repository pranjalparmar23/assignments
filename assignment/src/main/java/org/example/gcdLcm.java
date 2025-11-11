package org.example;
import java.util.Scanner;

public class gcdLcm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        System.out.println(GCD(n1, n2));
        System.out.println(LCM(n1, n2));
    }

    static int GCD(int n1,int n2){
        // initially set to gcd
        int gcd = 1;
        for (int i = 1; i <= n1 && i <= n2; ++i) {
            // check if i perfectly divides both n1 and n2
            if (n1 % i == 0 && n2 % i == 0)
                gcd = i;
        }
        return gcd;
    }

    static int LCM(int n1, int n2){
        return (n1 * n2) / GCD(n1, n2);
    }
}
