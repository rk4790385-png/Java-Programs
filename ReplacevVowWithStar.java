package com.strings;
import java.util.Scanner;

public class ReplacevVowWithStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str = sc.nextLine();
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                result += "*";
            } else {
                result += ch;
            }
        }

        System.out.println("Replacing Vowels with * : " + result);
        
        sc.close();
    }
}
