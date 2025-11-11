package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class wordFrequency {
    static void wordFreq(String str) {
        Map<String, Integer> hashmap = new HashMap<>();
        String[] arr = str.split(" ");
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            if (hashmap.containsKey(arr[i])) {
                hashmap.put(arr[i], hashmap.get(arr[i]) + 1);
            } else {
                hashmap.put(arr[i], 1);
            }
        }
        for (Map.Entry<String, Integer> entry : hashmap.entrySet()) {
            System.out.println(entry.getKey() + "-" + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Input: ");
        String str = sc.nextLine();
        wordFreq(str);
    }
}
