package com.strings;
import java.util.*;

public class StringCompression {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Length of the String: ");
        int n = scanner.nextInt();
        System.out.println("Enter the String: ");
        char[] chars = new char[n];

        for (int i = 0; i < n; i++) {
            chars[i] = scanner.next().charAt(0);
        }

        System.out.println("The length of the compressed String: " + compress(chars));
        scanner.close();
    }

    public static int compress(char[] chars) {

        String result = "";
        int count = 1;

        for (int i = 0; i < chars.length; i++) {

            if (i < chars.length - 1 && chars[i] == chars[i + 1]) {
                count++;
            } else {
                result += chars[i];

                if (count > 1) {
                    result += count;
                }

                count = 1;
            }
        }

        return result.length();
    }
}