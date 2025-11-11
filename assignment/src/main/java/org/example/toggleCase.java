package org.example;

import java.util.Scanner;

public class toggleCase {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String str = sc.nextLine();
        String str2 = "";
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isLowerCase(ch)){
                str2 += Character.toUpperCase(ch);
            }
            else if(Character.isUpperCase(ch)){
                str2 += Character.toLowerCase(ch);
            }
            else{
                str2 += ch;
            }
        }
        System.out.println(str2);
    }
}
