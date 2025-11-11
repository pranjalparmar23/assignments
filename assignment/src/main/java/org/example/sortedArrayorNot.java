package org.example;

import java.util.Scanner;

public class sortedArrayorNot {
    static boolean checkAscending(int[] nums){
        int n = nums.length - 1;
        for(int i = 0; i < n; i++){
            if(nums[i] != nums[i + 1] && nums[i] > nums[i + 1]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkDescending(int[] nums){
        int n = nums.length - 1;
        for(int i = 0; i < n; i++){
            if(nums[i] != nums[i + 1] && nums[i] < nums[i + 1]) {
                return false;
            }
        }
        return true;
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
        if(checkAscending(nums)){
            System.out.println("Array is sorted in ascending order");
        }
        else if(checkDescending(nums)){
            System.out.println("Array is sorted in descending order");
        }
        else{
            System.out.println("Unsorted Array");
        }
    }
}
