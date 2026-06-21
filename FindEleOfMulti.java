package com.dsa;

public class FindEleOfMulti 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		int[] arr = {8, 7, 6, 4, 1};
		int target = 28;
		
		for (int i = 0; i <= arr.length - 1; i++)
		{
			for (int j = i + 1; j <= arr.length - 1; j++) 
			{
				int multi = arr[i] * arr[j];
				if (multi == target) {
					System.out.println("The multiplication of these two numbers: " + arr[i] + " * " + arr[j] + " = " + target);
					return;
				}
			}
		}
		
		System.out.println("No pair found...");

	}

}
