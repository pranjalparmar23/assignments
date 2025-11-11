package org.example;
import java.util.*;
import java.lang.*;

public class palindromeChecker {
    static int reverse(int n){
        int ans = 0;
        while(n>0){
            int rem = n % 10;
            ans = ans * 10 + rem;
            n = n / 10;
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input:");
        int n = sc.nextInt();
        int n1 = reverse(n);
        System.out.println("Reverse Number :"+n1);
        String str1 = String.valueOf(n1);
        //String str1 = "" + n1;  //both are used to convert int to string
        int i=0;
        int j= str1.length() - 1;
        boolean flag = true;
        while(i <= j){
            //str[i] is used for Arrays for string we use charAt(i)
            if(str1.charAt(i) != str1.charAt(j)){
                flag = false;
                break;
            }
            i++;
            j--;
        }
        if(!(flag)){
            System.out.println("Not Palindrome");
        }
        else{
            System.out.println("Palindrome");
        }
    }
}
