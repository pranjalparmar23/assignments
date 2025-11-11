package org.example;

import java.util.HashSet;
import java.util.Scanner;

public class removeDuplicates {
    static HashSet<Integer> removeDuplicate(int[] nums){
        HashSet<Integer> hashset = new HashSet<>();
        for(int num: nums){
            hashset.add(num);
        }
        return hashset;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Input: ");
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(removeDuplicate(nums));
    }
}
