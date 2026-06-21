package com.strings;
import java.util.Scanner;

public class CountingWords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the String: ");
		String str = sc.nextLine();
		String[] words = str.split(" ");
		
		System.out.println("Word Count: " + words.length);
		
		sc.close();
	}

}
