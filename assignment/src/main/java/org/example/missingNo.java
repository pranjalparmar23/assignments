package org.example;

import java.util.Scanner;

public class missingNo {
    static int missingNumber(int[] nums){
        int n = nums.length + 1;
        long sum = 0;
        for(int num: nums){
            sum += num;
        }
        long totalSum = n * (n + 1) / 2;
        int ans = (int) (totalSum - sum);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Input: ");
        for(int i = 0; i < n; i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(missingNumber(nums));
    }
}
