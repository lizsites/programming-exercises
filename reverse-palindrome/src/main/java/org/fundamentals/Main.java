package org.fundamentals;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println("Hello and welcome!");
        assert Solution.isPalindrome("A man, a plan, a canal: Panama");
        assert !Solution.isPalindrome("race a car");
        assert Solution.isPalindrome(" ");
        assert !Solution.isPalindrome(" rs");
    }

    /*
    Rules of a palindrome:
    1. Strip all non-letter characters
    2. Check for even number of characters
    3. there can only be one uneven
    4. You can only delete one character!
     */
    static class Solution {
        static boolean isPalindrome(String s) {
            boolean palindromeFound = false;
            s = stripString(s);
            String reverseS = reverseString(s);
            palindromeFound = s.equals(reverseS);
            return palindromeFound;
        }

        static String stripString(String s) {
            s = s.trim().replaceAll("[^a-zA-Z0-9]","").toLowerCase();
            System.out.println(s);
            return s;
        }

        static String reverseString(String s) {
            StringBuilder sb = new StringBuilder(s);
            s = sb.reverse().toString();
            return s;
        }
    }
}





