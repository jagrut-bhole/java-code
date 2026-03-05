package BinarySearch;

/*******************************************************
 Name: Jagrut
 Created on: 25-02-2026 / 07:29
 Project Name: KunalKushawaJAVA
 ********************************************************/
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = new int[]{2, 4, 6, 9, 11, 12, 14, 20, 36, 48};

        int target = 12;
        int ans = search(arr,target);
        System.out.println("Answer is: " + ans);

    }

    static int search(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}


