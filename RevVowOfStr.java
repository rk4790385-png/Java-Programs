package com.strings;

import java.util.*;

public class RevVowOfStr {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the String: ");
        String s = scanner.nextLine();

        System.out.println("The reversing vowels of String: " + reverseVowels(s));

        scanner.close();
    }

    public static String reverseVowels(String s) {

        String vowels = "";

        // Store all vowels
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {

                vowels += ch;
            }
        }

        String result = "";
        int j = vowels.length() - 1;

        // Replace vowels with reversed vowels
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {

                result += vowels.charAt(j);
                j--;
            } else {
                result += ch;
            }
        }

        return result;
    }
}