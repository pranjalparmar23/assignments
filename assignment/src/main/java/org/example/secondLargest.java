package org.example;

import java.util.Scanner;

public class secondLargest {
    static int sLargest(int[] nums){
        int largest = nums[0];
        int sLargest = -1;
        for(int i = 1; i < nums.length; i++){
            if(nums[i] > largest){
                sLargest = largest;
                largest = nums[i];
            }
            else if(nums[i] < largest && nums[i] > sLargest) {
                sLargest = nums[i];
            }
        }
        return sLargest;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Input: ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(sLargest(arr));
    }
}
