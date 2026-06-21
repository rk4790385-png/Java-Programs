package com.dsa;

public class FindElemofSum 
{
	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int[] arr = {5, 8, 15, 24, 26, 44, 65};
		int target = 50;
		
		for (int i = 0; i <= arr.length - 1; i++) 
		{
			for (int j = i + 1; j <= arr.length - 1; j++) 
			{
				int sum = arr[i] + arr[j];
				if (sum == target)
				{
					System.out.println("The sum of these two numbers: " + arr[i] + " + " + arr[j] + " = " + target);
					return;
				}
			}
		}
	}
}
