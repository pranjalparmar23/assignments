package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class anagramChecker {
    static boolean anagram(String s1, String s2){
        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        if(Arrays.equals(ch1, ch2)){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter s1: ");
        String str1 = sc.nextLine();
        System.out.println("Enter s2: ");
        String str2 = sc.nextLine();
        if(anagram(str1, str2)){
            System.out.println("Is Anagram");
        }
        else{
            System.out.println("Not Anagram");
        }
    }
}
