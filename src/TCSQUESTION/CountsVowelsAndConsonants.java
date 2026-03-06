package TCSQUESTION;

import java.util.HashSet;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 19:43
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class CountsVowelsAndConsonants {
    public static void main(String[] args) {
        String str = "Hello world";

        int[] answer = count2(str);
        System.out.println("Vowels are: "+answer[0]);
        System.out.println("Consonants are: "+answer[1]);
    }

    static int[] count(String str) {
       int[] result = {0,0};

       str = str.toLowerCase();

       char[] vowels = {'a', 'e', 'i', 'o', 'u'};

       HashSet<Character> set = new HashSet<>();

       for(char c : vowels) {
           set.add(c);
       }

       for(int i = 0 ; i < str.length() ; i++) {
           char ch = str.charAt(i);

           if(Character.isLetter(ch)) {
               if(set.contains(ch)) {
                   result[0] += 1;
               } else {
                   result[1] += 1;
               }
           }
       }

       return result;
    }

    static int[] count2(String str) {
        int vowels = 0;
        int consonants = 0;

        str = str.toLowerCase();

        for(int i = 0 ; i < str.length() ; i++) {
            char ch = str.charAt(i);

            if(Character.isLetter(ch)) {
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return new int[] {vowels, consonants};
    }
}
