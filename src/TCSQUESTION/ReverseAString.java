package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 18:57
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class ReverseAString {
    public static void main(String[] args) {
        String str = "hello";
        String answer = reverseString(str);

        System.out.println("Reverse of String is: "+answer);
    }
    static String reverseString(String str) {

        char[] arr = str.toCharArray();

        int j = arr.length - 1;
        int i = 0;

        while(i < j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        return new String(arr);
    }
}
