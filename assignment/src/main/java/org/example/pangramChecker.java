package org.example;

import java.util.HashSet;
import java.util.Scanner;

public class pangramChecker {
    static boolean pangram(String str){
        str = str.toLowerCase();
        HashSet<Character> hashset = new HashSet<>();
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(ch >= 'a' && ch <= 'z'){
                hashset.add(ch);
            }
        }
        if(hashset.size() == 26){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input: ");
        String str = sc.nextLine();
        if(pangram(str)){
            System.out.println("Valid String");
        }
        else{
            System.out.println("Invalid String");
        }
    }
}
