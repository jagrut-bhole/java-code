package TCSQUESTION;

/*******************************************************
 Name: Jagrut
 Created on: 06-03-2026 / 11:28
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class SecondLargestElementInArray {
    public static void main(String[] args) {
//        Q1] Second largest element in an array
        int[] arr = {12, 35, 1, 10, 34, 1};

        int secondLargestAnswer = secondlargest(arr);
        System.out.println("Second largest: "+secondLargestAnswer);
    }

    static int secondlargest(int[] arr) {
        int largest = arr[0];

        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0 ; i < arr.length ; i++) {
            if(largest < arr[i]) {
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }
}
