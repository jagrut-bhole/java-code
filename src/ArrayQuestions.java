
/*******************************************************
 Name: Jagrut
 Created on: 04-11-2025 / 16:46
 Project Name: KunalKushawaJAVA
 ********************************************************/
import java.util.Arrays;

class ArrayQuestions {
    public static void main(String[] args) {

        int[] arr = { 12, 18, 55, 32, 99, 41 };
        System.out.print("Given array is ");
        System.out.println(Arrays.toString(arr));

        // swaping two numbers
        // swap(arr,1,4);
        // System.out.println(Arrays.toString(arr));

        // reverseing the array
        // reverse(arr);
        // System.out.println(Arrays.toString(arr));

        // finding the max element from the array
        // int number = max(arr);
        // System.out.println("Max element is " + number);

        // finding the max element between the range
        // int number = maxRange(arr, 0, 3);
        // System.out.println("Max element is " + number);
    }

    static void swap(int[] arr, int start, int end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }

    static void reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    static int max(int[] arr) {
        int maxVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (maxVal < arr[i]) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

    static int maxRange(int[] arr, int start, int end) {
        // edge cases....
        if (end > start) {
            return -1;
        }
        if (arr == null) {
            return -1;
        }
        int maxVal = arr[start];
        for (int i = start; i < end; i++) {
            if (maxVal < arr[i]) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}