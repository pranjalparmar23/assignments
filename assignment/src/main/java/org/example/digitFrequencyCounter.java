package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class digitFrequencyCounter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        int in = sc.nextInt();
        String str = String.valueOf(in);
        Map<Character, Integer> hashmap = new HashMap<>();
        for(char ch: str.toCharArray()){
            hashmap.put(ch, hashmap.getOrDefault(ch, 0) + 1);
        }
        hashmap.forEach((digit, count) -> System.out.println("Digit " + digit + " - " + count + " times"));
    }
}
