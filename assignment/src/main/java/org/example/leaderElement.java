package org.example;
import java.util.ArrayList;
import java.util.Scanner;

public class leaderElement {
    static ArrayList<Integer> leader(int[] nums){
        int n = nums.length;
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i < n; i++){
            int j;
            for(j = i + 1; j<n; j++){
                if(nums[i] < nums[j]){
                    break;
                }
            }
            if(j == n){
                arr.add(nums[i]);
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.print("Input: ");
        for(int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        ArrayList<Integer> list = leader(nums);
        for(int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
    }
}
