package TCSQUESTION;

import java.util.HashMap;
import java.util.HashSet;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 20:48
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class CheckStringsAreAnagrams {
    public static void main(String[] args) {
        String s1 = "anagram";
        String s2 = "nagaram";

        boolean answer = checkAnagram(s1, s2);

        if (answer) {
            System.out.println("Strings are anagrams of each other");
        } else {
            System.out.println("Strings are not anagrams of each other");
        }
    }

    static boolean checkAnagram(String s1, String s2) {

        if(s1.length() != s2.length()) {
            return false;
        }

        int[] count = new int[26];

        for(int i = 0 ; i < s1.length() ; i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }

        for(int c : count) {
            if(c != 0) {
                return false;
            }
        }

        return true;

    }
}
