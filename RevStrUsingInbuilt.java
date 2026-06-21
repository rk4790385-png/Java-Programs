package com.strings;
import java.util.Scanner;

public class RevStrUsingInbuilt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String to be Reversed: ");
		String str = sc.nextLine();
		StringBuffer revStr = new StringBuffer(str).reverse();
		
		System.out.println("Reversed String using In-Built method: " + revStr);
		sc.close();
	}

}
