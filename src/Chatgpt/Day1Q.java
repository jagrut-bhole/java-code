package Chatgpt;

import java.util.Arrays;

/*******************************************************
 Name: Jagrut
 Created on: 25-02-2026 / 13:17
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class Day1Q {
    public static void main(String[] args) {
        int[] arr = new int[] { 5,4 ,3 ,2 ,1 };
        int[] ans = reverseArray(arr);
        System.out.println(Arrays.toString(ans));
    }

    static  int[] reverseArray(int[] arr) {

        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
             int temp = arr[start];
             arr[start] = arr[end];
             arr[end] = temp;
             start++;
             end--;
         }

        return arr;
    }
}
