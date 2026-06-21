package com.dsa;
import java.util.*;

public class Selectionsortingsx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String[] strArr = sc.nextLine().trim().replace("[","").replace("]","").split(", ");
		
		int[] arr = new int[strArr.length];
		for (int i = 0; i <= strArr.length - 1; i++) {
			arr[i] = Integer.parseInt(strArr[i]);
		}
		
		selectionSort(arr);
		System.out.println(Arrays.toString(arr));
		sc.close();
	}
	
	public static void selectionSort(int[] arr) {
		for (int i = 0; i <= arr.length - 2; i++) {
			int max = arr[i];
			int maxIndex = i;
			for (int j = i + 1; j <= arr.length - 1; j++) {
				if (arr[j] > max) {
					max = arr[j];
					maxIndex = j;
				}
			}
			int temp = arr[i];
			arr[i] = arr[maxIndex];
			arr[maxIndex] = temp;
		}
		
	}

}
