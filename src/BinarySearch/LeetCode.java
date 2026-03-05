package BinarySearch;

/*******************************************************
 Name: Jagrut
 Created on: 01-03-2026 / 12:35
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class LeetCode {
    public static void main(String[] args) {
        int[] arr = new int[] {2, 3, 5, 9, 14, 16, 18};

        int target = 15;

        int ans1 = ceilingOfNumber(arr, target);

        int ans2 = flooringOfNumber(arr, target);

        System.out.println("Answer of Ceiling is: "+ ans1);

        System.out.println("Answer of Flooring is: "+ ans2);

    }

    static int ceilingOfNumber(int[] arr, int target) {
        int start = 0; // 4 -> 14
        int end = arr.length - 1; // 6 -> 18

        while(start <= end) {
            int middle = start + (end - start) / 2; // 16

            if(target == arr[middle]) {
                return middle;
            }

            if(target > arr[middle]) {
                start = middle + 1;
            } else if (target < arr[middle]){
                end = middle - 1;
            }
        }
        return arr[start];
    }

    static int flooringOfNumber(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while(start <= end) {
            int middle = start + (end - start) / 2;

            if(target <= arr[middle]){
                end = middle - 1;
            } else if( target > arr[middle]) {
                start = middle + 1;
            } else {
                return middle;
            }
        }
        return arr[end];
    }
}
