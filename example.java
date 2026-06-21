package com.dsa;

import java.io.BufferedReader;

import java.io.InputStreamReader;
import java.io.IOException;

public class example {

    // Binary Search Method
    public static boolean binarySearch(String[] arr, String key) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int cmp = arr[mid].compareTo(key);

            if (cmp == 0) {
                return true;
            }
            else if (cmp < 0) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());

        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = br.readLine();
        }

        String key = br.readLine();

        if (binarySearch(arr, key)) {
            System.out.println("Student Found");
        } else {
            System.out.println("Student Not Found");
        }
    }
}