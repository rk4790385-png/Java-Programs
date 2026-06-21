package com.arraysandstrings;

import java.util.*;

public class TwoSumReturnIndicesOftwoNo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the Array Size: ");
        int n = scanner.nextInt();
        System.out.println("Enter the Array elements: ");
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        
        System.out.println("Enter the target: ");
        int target = scanner.nextInt();

        int left = 0;
        int right = n - 1;

        while (left < right) {

            int sum = arr[left] + arr[right];

            if (sum == target) {
                System.out.println("The Sum of two numbers that return the indices of two numbers: " + "[" + (left + 1) + ", " + (right + 1) + "]");
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }

        scanner.close();
    }
}