package org.fundamentals;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        assert Solution.validPalindrome("aba");
        assert Solution.validPalindrome("abca");
        assert !Solution.validPalindrome("abc");
    }

    static class Solution {

        /*
        Rules of the palindrome
        1. You can only remove one character
        2. Afterward, you must establish if the result is a palindrome
        3. You cannot change the order of the characters
        4. Therefore, you must count the number of odd appearing characters
        5. If you have more than two, you don't have a palindrome
        6. If you have two, you have to test what happens if you remove the most middle appearing one
        7. Therefore, you need to find the most middle appearing one
         */
        static boolean validPalindrome(String s) {
            boolean palindromeFound;


            return false;
        }

        


    }
}
