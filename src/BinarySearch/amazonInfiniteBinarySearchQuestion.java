package BinarySearch;

/*******************************************************
 Name: Jagrut
 Created on: 05-03-2026 / 23:06
 Project Name: K~unalKushawaJAVA
 ********************************************************/
public class amazonInfiniteBinarySearchQuestion {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int target = 10;
        int answer = ans(arr, target);
        if(answer == -1) {
            System.out.println("Target not found!! Code error");
            System.out.println(answer);
        }
        else System.out.println("Target lies on index: " +answer);
    }

    static int ans(int[] arr, int target) {
        int start = 0;
        int end = 1;

        while(target > arr[end]) {
            int newStart = end + 1;
            end = end + (end - start + 1) * 2;
            start = newStart;
        }
        int answer = binarySearch(arr, target, start, end);

        return  answer;
    }

    static int binarySearch(int[] arr, int target, int start, int end) {

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            }

            if(target == arr[mid]) {
                return mid;
            }
        }
        return -1;
    }
}
