package org.example;

import java.util.Scanner;

public class vowelAndConsonants {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        String str = sc.nextLine();

        int n = str.length();
        int vcount = 0;
        int ccount = 0;
        str = str.toLowerCase();

        for(int i = 0; i < n ; i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                vcount++;
            }
            else{
                ccount++;
            }
        }
        System.out.println("Vowel count: " +vcount);
        System.out.println("Consonant count: " +ccount);
    }
}
