import java.io.*;
import java.util.*;

 class LongestPalindrome {
   
    private static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }

    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";

        String longest = "";
        for (int i = 0; i < s.length(); i++) {
        
            String p1 = expandAroundCenter(s, i, i);
            if (p1.length() > longest.length()) {
                longest = p1;
            }

           
            String p2 = expandAroundCenter(s, i, i + 1);
            if (p2.length() > longest.length()) {
                longest = p2;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        String s = "babad";
        System.out.println("Longest Palindromic Substring: " + longestPalindrome(s));
    }
}
