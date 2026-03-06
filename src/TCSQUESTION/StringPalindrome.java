package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 18:33
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class StringPalindrome {
    public static void main(String[] args) {
        String str = "A man a plan a canal Panama";

        Boolean answer = checkPalindrome(str);

        if(answer) {
            System.out.println("It is the palindrome");
        } else {
            System.out.println("It is not a palindrome");
        }
    }

    static boolean checkPalindrome(String str) {
        int i = 0;
        int j = str.length() - 1;

        while (i < j) {
            while (i < j && !Character.isLetterOrDigit(str.charAt(i))) {
                i++;
            }
            while (i < j && !Character.isLetterOrDigit(str.charAt(j))) {
                j--;
            }

            char a = Character.toLowerCase(str.charAt(i));
            char b = Character.toLowerCase(str.charAt(j));

            if(a != b) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
