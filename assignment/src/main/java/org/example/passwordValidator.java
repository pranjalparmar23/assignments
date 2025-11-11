package org.example;

import java.util.Scanner;

public class passwordValidator {
    static boolean validPassword(String str){
        boolean isUpperCasePresent = false;
        boolean isLowerCasePresent = false;
        boolean isDigitPresent = false;
        boolean isSpecialCharacterPresent = false;
        String specialCharacter = "!@#$%^&*()";
        if(str.length() < 8){
            return false;
        }
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isUpperCase(ch)){
                isUpperCasePresent = true;
            }
            else if(Character.isLowerCase(ch)){
                isLowerCasePresent = true;
            }
            else if(Character.isDigit(ch)){
                isDigitPresent =true;
            }
            else if(specialCharacter.contains(ch + "")){
                isSpecialCharacterPresent = true;
            }
        }
        return isUpperCasePresent && isLowerCasePresent && isDigitPresent && isSpecialCharacterPresent;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String str = sc.nextLine();
        if(validPassword(str)){
            System.out.println("Strong Password");
        }
        else {
            System.out.println("Password does not meet it's conditions");
        }
    }
}
