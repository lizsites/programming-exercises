package org.fundamentals;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println("Hello and welcome!");
        assert(Solution.isPalindrome("A man, a plan, a canal: Panama"));
        assert(Solution.isPalindrome("race a car"));
        assert(Solution.isPalindrome(" "));
    }


    static class Solution {
        static boolean isPalindrome(String s) {
            IO.println(s);
            return false;
        }
    }
}





