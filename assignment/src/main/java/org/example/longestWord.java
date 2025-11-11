package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class longestWord {

    static String findLongestWord(String str){
        HashMap<String, Integer> hashmap = new HashMap<>();
        String[] s = str.split(" ");
        for(int i = 0; i < s.length; i++){
            hashmap.put(s[i], s[i].length());
        }
        String longestWord = " ";
        int maxLength = 0;
        for(Map.Entry<String, Integer> entry: hashmap.entrySet()){
            if(entry.getValue() > maxLength){
                maxLength = entry.getValue();
                longestWord = entry.getKey();
            }
        }
        return longestWord;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String str = sc.nextLine();
        System.out.println(findLongestWord(str));
    }
}
