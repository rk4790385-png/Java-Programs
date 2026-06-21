package com.arraysandstrings;
import java.util.*;

public class ConatinerWithMostWater 
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array size: " );
		int n = sc.nextInt();
		
		System.out.println("Enter the Array elements: ");
		int[] arr = new int[n];
		
		for (int i = 0; i < arr.length; i++) 
		{
			arr[i] = sc.nextInt();
		}
		
		int area = maxArea(arr);
		System.out.println("Max Area for a container to hold water: " + area);
		sc.close();
		
	}
	
	static int maxArea(int[] height) 
	{
		int left = 0;
		int right = height.length - 1;
		int maxArea = 0;
		
		while (left < right) 
		{
			int length = Math.min(height[left], height[right]);
			int width = right - left;
			int area = length * width;
			
			if (area > maxArea)
			{
				maxArea = area;
			}
			
			if (height[left] < height[right])
			{
				left++;
			} else 
			{
				right--;
			}
		}
		
		return maxArea;
	}
}
